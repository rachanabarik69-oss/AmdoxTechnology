package com.TaskmanagementToolB_7.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementToolB_7.Enum.SprintState;
import com.TaskmanagementToolB_7.entity.Sprint;

@Repository
public interface SprintRepository  extends JpaRepository<Sprint,Long>{

//	List<Sprint> findByProjectId(Long projectId);
	List<Sprint> findBySprintstate(SprintState sprintState);
	

}

