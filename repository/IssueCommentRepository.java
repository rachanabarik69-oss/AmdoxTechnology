package com.TaskmanagementToolB_7.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementToolB_7.entity.IssueComment;

@Repository
public interface IssueCommentRepository extends JpaRepository<IssueComment,Long> {
	List<IssueComment> findByIssueIdOrderByCreatedAtAsc(Long issueId);

}

