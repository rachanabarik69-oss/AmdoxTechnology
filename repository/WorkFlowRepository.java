package com.TaskmanagementToolB_7.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementToolB_7.entity.WorkFlow;


@Repository

public interface WorkFlowRepository extends JpaRepository<WorkFlow,Long> {

	Optional<WorkFlow> findByName(String name);
}
