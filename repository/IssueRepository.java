package com.TaskmanagementToolB_7.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementToolB_7.Enum.IssueStatus;
import com.TaskmanagementToolB_7.entity.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue,Long> {


	Optional<Issue> findByIssueKey(String issueKey);
	List<Issue> findByAssigneeEmail(String assigneeEmail);
	List<Issue> findByIssueStatus(IssueStatus issueStatus);
	List<Issue> findBySprintId(Long sprintId);
}

