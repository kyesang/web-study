package com.study.lesson08;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceUnitUtil;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@DataJpaTest
class MemberRepositoryTest {

	@Autowired
	MemberRepository memberRepository;

	@Autowired
	TeamRepository teamRepository;

	@Autowired
	EntityManager em;

	@BeforeEach
	void setUp() {
		Team red = teamRepository.save(new Team("red"));
		Team blue = teamRepository.save(new Team("blue"));

		memberRepository.save(new Member("kim", 20, "seoul", red));
		memberRepository.save(new Member("lee", 30, "seoul", red));
		memberRepository.save(new Member("park", 25, "busan", blue));
		memberRepository.save(new Member("kimchi", 40, "seoul", blue));
		memberRepository.save(new Member("choi", 35, "busan", blue));
		em.flush();
		em.clear();
	}

	@Test
	void 이름으로_조회() {
		assertThat(memberRepository.findByName("kim")).extracting(Member::getName).containsExactly("kim");
	}

	@Test
	void 나이_이상() {
		assertThat(memberRepository.findByAgeGreaterThanEqual(30))
				.extracting(Member::getName).containsExactlyInAnyOrder("lee", "kimchi", "choi");
	}

	@Test
	void 도시별_나이_내림차순() {
		assertThat(memberRepository.findByCityOrderByAgeDesc("seoul"))
				.extracting(Member::getName).containsExactly("kimchi", "lee", "kim");
	}

	@Test
	void 존재_여부() {
		assertThat(memberRepository.existsByName("park")).isTrue();
		assertThat(memberRepository.existsByName("nobody")).isFalse();
	}

	@Test
	void 도시별_개수() {
		assertThat(memberRepository.countByCity("seoul")).isEqualTo(3);
		assertThat(memberRepository.countByCity("busan")).isEqualTo(2);
	}

	@Test
	void 이름_포함_검색() {
		assertThat(memberRepository.search("kim"))
				.extracting(Member::getName).containsExactlyInAnyOrder("kim", "kimchi");
	}

	@Test
	void 페이징() {
		Page<Member> page = memberRepository.findByCity("seoul", PageRequest.of(0, 2, Sort.by("age")));

		assertThat(page.getTotalElements()).isEqualTo(3);
		assertThat(page.getTotalPages()).isEqualTo(2);
		assertThat(page.getContent()).extracting(Member::getName).containsExactly("kim", "lee");
	}

	@Test
	void 팀_이름으로_조회() {
		assertThat(memberRepository.findByTeamName("red"))
				.extracting(Member::getName).containsExactlyInAnyOrder("kim", "lee");
	}

	@Test
	void fetch_join_은_팀까지_한번에_로딩한다() {
		List<Member> members = memberRepository.findAllWithTeam();
		PersistenceUnitUtil util = em.getEntityManagerFactory().getPersistenceUnitUtil();

		assertThat(members).hasSize(5);
		// 지연 로딩(LAZY)인 team 이 이미 초기화되어 있어야 합니다. (추가 쿼리 없음)
		assertThat(members).allMatch(m -> util.isLoaded(m, "team"));
		assertThat(members).allMatch(m -> util.isLoaded(m.getTeam()));
	}

	@Test
	void n_plus_1_관찰(){
		memberRepository.findAllWithTeam().forEach(m -> m.getTeam().getName());
	}
}
