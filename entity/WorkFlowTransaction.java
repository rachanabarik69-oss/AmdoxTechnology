package com.TaskmanagementToolB_7.entity;

import com.TaskmanagementToolB_7.Enum.IssueStatus;
import com.TaskmanagementToolB_7.Enum.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="work_flows_transaction")


public class WorkFlowTransaction {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Enumerated(EnumType.STRING)
    @Column(name = "from_status")
    private IssueStatus from;
	
	 @Enumerated(EnumType.STRING)
	    @Column(name = "to_status")
	    private IssueStatus to;
	
	private String actionName;
	
	@Enumerated(EnumType.STRING)
	private Role allowedRole;
	
	@ManyToOne
	@JoinColumn(name="workflow_id")
	@JsonIgnore
	private WorkFlow workFlow;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public IssueStatus getForm() {
		return from;
	}

	public void setForm(IssueStatus from) {
		this.from = from;
	}

	public IssueStatus getTo() {
		return to;
	}

	public void setTo(IssueStatus to) {
		this.to = to;
	}

	public String getActionName() {
		return actionName;
	}

	public void setActionName(String actionName) {
		this.actionName = actionName;
	}

	public Role getAllowedRole() {
		return allowedRole;
	}

	public void setAllowedRole(Role allowedRole) {
		this.allowedRole = allowedRole;
	}

	public WorkFlow getWorkFlow() {
		return workFlow;
	}

	public void setWorkFlow(WorkFlow workFlow) {
		this.workFlow = workFlow;
	}
	
	
}

	
