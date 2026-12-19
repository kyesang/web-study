package com.study.lesson08;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * 아래 default 메서드들은 "빈 껍데기" 입니다. (그래서 테스트가 실패합니다)
 * 각 메서드를 default 구현 없이 "추상 메서드 선언"으로 바꿔서 완성하세요.
 *
 * 예) 이렇게 되어 있는 것을
 *       default List<Member> findByName(String name) { throw ... }
 *     이렇게 바꿉니다.
 *       List<Member> findByName(String name);
 *
 * 메서드 이름 규칙(쿼리 메서드)이나 @Query(JPQL) 로 쿼리를 만들어 보세요.
 */
public interface MemberRepository extends JpaRepository<Member, Long> {

	// TODO 1. 이름이 정확히 일치하는 회원
	List<Member> findByName(String name);

	// TODO 2. 나이가 age 이상인 회원 (GreaterThanEqual)
	List<Member> findByAgeGreaterThanEqual(int age);

	// TODO 3. 도시가 city 인 회원을 나이 내림차순으로 (OrderBy...Desc)
	List<Member> findByCityOrderByAgeDesc(String city);

	// TODO 4. 해당 이름의 회원이 존재하는가 (existsBy...)
	boolean existsByName(String name);
		
	// TODO 5. 도시별 회원 수 (countBy...)
	long countByCity(String city);
	
	// TODO 6. 이름에 keyword 가 "포함"된 회원. 메서드 이름 대신 @Query(JPQL) 로 작성해 보세요.
	//         JPQL 힌트: select m from Member m where m.name like %:keyword%   (파라미터에 @Param("keyword"))
	@Query("select m from Member m where m.name like %:keyword%")
	List<Member> search(String keyword);

	// TODO 7. 도시로 조회하되 페이징 (Pageable 을 마지막 파라미터로 받으면 Page<T> 를 돌려줄 수 있음)
	Page<Member> findByCity(String city, Pageable pageable);

	// TODO 8. 팀 이름으로 회원 조회 (연관 엔티티 속성 탐색: findByTeamName)
	List<Member> findByTeamName(String teamName);

	// TODO 9. 회원과 팀을 한 번의 쿼리로 같이 가져오기 (JPQL fetch join) -> N+1 문제 해결
	//         select m from Member m join fetch m.team
	@Query("select m from Member m join fetch m.team")
	List<Member> findAllWithTeam();
}
