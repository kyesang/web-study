package com.study.lesson08;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.persistence.EntityManager;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;

@DataJpaTest
class ChallengeTest {

	@Autowired
	MemberRepository memberRepository;

	@Autowired
	TeamRepository teamRepository;

	@Autowired
	EntityManager em;

	Long redId;

	@BeforeEach
	void setUp() {
		Team red = teamRepository.save(new Team("red"));
		Team blue = teamRepository.save(new Team("blue"));
		redId = red.getId();

		memberRepository.save(new Member("kim", 20, "seoul", red));
		memberRepository.save(new Member("lee", 30, "seoul", red));
		memberRepository.save(new Member("park", 25, "busan", blue));
		memberRepository.save(new Member("kimchi", 40, "seoul", blue));
		memberRepository.save(new Member("choi", 35, "busan", blue));
		em.flush();
		em.clear();
	}

	@Test
	void 나이_많은_2명() {
		assertThat(memberRepository.findTop2ByOrderByAgeDesc())
				.extracting(Member::getName).containsExactly("kimchi", "choi");
	}

	@Test
	void 도시와_나이_범위() {
		assertThat(memberRepository.findByCityAndAgeBetween("seoul", 25, 40))
				.extracting(Member::getName).containsExactlyInAnyOrder("lee", "kimchi");
	}

	@Test
	void slice_는_다음_페이지_여부만_안다() {
		Slice<Member> first = memberRepository.findSliceByCity("seoul", PageRequest.of(0, 2, Sort.by("age")));
		Slice<Member> second = memberRepository.findSliceByCity("seoul", PageRequest.of(1, 2, Sort.by("age")));

		assertThat(first.getContent()).hasSize(2);
		assertThat(first.hasNext()).isTrue();
		assertThat(second.getContent()).hasSize(1);
		assertThat(second.hasNext()).isFalse();
	}

	@Test
	void 양방향_Team_에서_Member_목록_조회() {
		Team red = teamRepository.findById(redId).orElseThrow();

		List<Member> members = red.getMembers();   // LAZY: 이 시점에 쿼리가 나간다 (테스트가 트랜잭션 안이라 가능)

		assertThat(members).extracting(Member::getName).containsExactlyInAnyOrder("kim", "lee");
	}
}
