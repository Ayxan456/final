package com.example.finalshop.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.finalshop.entity.AuthorityEntity;

import jakarta.transaction.Transactional;

@Repository
public interface AuthorityRepository extends JpaRepository<AuthorityEntity, Integer> {
	
	@Query(
		    value = "SELECT * FROM authorities WHERE username = :username",
		    nativeQuery = true
		)
		List<AuthorityEntity> findAuthoritiesByUsername( String username);

	
	@Modifying
	@Transactional
	@Query(value="insert into authorities(username, authority)"+"select ?1, authority from authority_list where user_num=1", nativeQuery = true)
	void addUserAuthorities(String username);	
	
}