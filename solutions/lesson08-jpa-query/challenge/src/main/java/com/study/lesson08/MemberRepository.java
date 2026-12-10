package com.study.lesson08;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MemberRepository extends JpaRepository<Member, Long> {

	List<Member> findByName(String name);

	List<Member> findByAgeGreaterThanEqual(int age);

	List<Member> findByCityOrderByAgeDesc(String city);

	boolean existsByName(String name);

	long countByCity(String city);

	@Query("select m from Member m where m.name like %:keyword%")
	List<Member> search(@Param("keyword") String keyword);

	Page<Member> findByCity(String city, Pageable pageable);

	List<Member> findByTeamName(String teamName);

	@Query("select m from Member m join fetch m.team")
	List<Member> findAllWithTeam();

	// 도전 1: 나이가 가장 많은 2명 (Top2 + OrderBy)
	List<Member> findTop2ByOrderByAgeDesc();

	// 도전 2: And + Between
	List<Member> findByCityAndAgeBetween(String city, int from, int to);

	// 도전 3: Slice 는 "다음 페이지가 있는지" 만 알면 되므로 count 쿼리를 날리지 않는다.
	Slice<Member> findSliceByCity(String city, Pageable pageable);
}
