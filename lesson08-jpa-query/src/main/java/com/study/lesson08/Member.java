package com.study.lesson08;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Member {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	private int age;

	private String city;

	// 연관관계: 여러 회원(Many) 이 한 팀(One) 에 속한다. 기본값(EAGER)이 아니라 LAZY 로 지연 로딩.
	@ManyToOne(fetch = FetchType.LAZY)
	private Team team;

	protected Member() {
	}

	public Member(String name, int age, String city, Team team) {
		this.name = name;
		this.age = age;
		this.city = city;
		this.team = team;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getCity() {
		return city;
	}

	public Team getTeam() {
		return team;
	}
}
