package com.TaskmanagementToolB_7.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TaskmanagementToolB_7.entity.UserProfileUpdate;


public interface UserProfileUpdateRepository extends 
JpaRepository<UserProfileUpdate,Long> {

	Optional<UserProfileUpdate> findByUserEmail(String userEmail);
}
