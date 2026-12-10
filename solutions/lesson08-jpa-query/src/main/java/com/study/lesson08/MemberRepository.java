package com.study.lesson08;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
}
