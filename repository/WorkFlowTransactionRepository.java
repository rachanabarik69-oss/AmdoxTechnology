package com.TaskmanagementToolB_7.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementToolB_7.Enum.IssueStatus;
import com.TaskmanagementToolB_7.entity.WorkFlowTransaction;

@Repository

public interface WorkFlowTransactionRepository
extends JpaRepository<WorkFlowTransaction, Long> {
	List<WorkFlowTransaction> findByWorkFlowId(Long workflowId);
//	List<WorkFlowTransaction> findByWorkFlowIdAndFromStatus(Long workFlowId,IssueStatus from);
	List<WorkFlowTransaction> findByWorkFlowIdAndFrom(
	        Long workFlowId,
	        IssueStatus from);
}
