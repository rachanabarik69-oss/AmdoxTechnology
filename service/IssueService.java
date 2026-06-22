package com.TaskmanagementToolB_7.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.TaskmanagementToolB_7.Enum.IssuePriority;
import com.TaskmanagementToolB_7.Enum.IssueStatus;
import com.TaskmanagementToolB_7.Enum.IssueType;
import com.TaskmanagementToolB_7.Enum.SprintState;
import com.TaskmanagementToolB_7.entity.Issue;
import com.TaskmanagementToolB_7.entity.IssueComment;
import com.TaskmanagementToolB_7.entity.Sprint;
import com.TaskmanagementToolB_7.repository.IssueCommentRepository;
import com.TaskmanagementToolB_7.repository.IssueRepository;
import com.TaskmanagementToolB_7.repository.SprintRepository;



@org.springframework.stereotype.Service
public class IssueService {

	@Autowired
	private IssueRepository issueRepo;
	
	@Autowired
	private IssueCommentRepository issueCommentRepo;
	
	@Autowired
	private SprintRepository sprintRepo;
	
	private String generatedKey(Long id) {
		return "PROJ-"+id;
		
	}
	
	@Transactional
	public Issue createIssue(Issue issue) {
		issue.setIssueType(issue.getIssueType() !=null? issue.getIssueType():IssueType.TASK);
		issue.setPriority(issue.getPriority() !=null? issue.getPriority():IssuePriority.MEDIUM);
		issue.setIssueStatus(IssueStatus.OPEN);
		
		Issue saved= issueRepo.save(issue);
		
		saved.setIssueKey(generatedKey(saved.getId()));
		
		return issueRepo.save(saved);
	}
	public List<Issue> findIssueByAssineeEmail(String userofficialEmail){
		return issueRepo.findByAssigneeEmail(userofficialEmail);
		
	}
	 
	public Issue findIssueById(Long id) {
		return issueRepo.findById(id).orElseThrow(()->new RuntimeException("Issue Not Found"));
		
	}
	
	public List<Issue> findIssueBySprint(Long sprintId) {
		return issueRepo.findBySprintId(sprintId);
		
	}
	
	@Transactional
	public Issue updateIssueStaus(Long id,IssueStatus issueStatus) {
		Issue issue= findIssueById(id);
		

		
		if(issueStatus==null ) {
			throw new RuntimeException("Status can Not be Null");
			
		}
		issue.setIssueStatus(issueStatus);
		return issueRepo.save(issue);
	}
	
	@Transactional
	public IssueComment addComment(Long issueId,String authorEmail,String body) {
		Issue issue = findIssueById(issueId);
		
		IssueComment comment = new IssueComment();
		
		comment.setIssueId(issue.getId());
		comment.setAuthorEmail(authorEmail);
		comment.setBody(body);
		
		return issueCommentRepo.save(comment);
	}
	
	@Transactional
	public Sprint createSprint(Sprint sprint) {
		if(sprint.getSprintstate()==null) {
			
			sprint.setSprintstate(SprintState.PLANNED);
			
		}
		
		return sprintRepo.save(sprint);
	}
	
	public List<Issue>getIssueBySprint(Long sprintId){
		return issueRepo.findBySprintId(sprintId);
		
	}
	
	public List<Issue>search(Map<String,String> filters){
		
		List<Issue>issues=issueRepo.findAll();
		if(filters.containsKey("assigneeEmail")) {
			
			String email = filters.get("assigneeEmail");
			issues=issues.stream().filter
					(i->email.equalsIgnoreCase(i.getAssigneeEmail())).
					collect(Collectors.toList());
			
				
		}
		if(filters.containsKey("IssueStatus")) {
			try {
				IssueStatus status = IssueStatus.valueOf(filters.get("IssueStatus"));
				return issueRepo.findByIssueStatus(status);
				
			} catch (Exception e) {
				throw new RuntimeException("Invalid Status in Filter");
			}
		}
		if(filters.containsKey("sprint")) {
			Long sprintId=Long.valueOf(filters.get("sprint"));
			return getIssueBySprint(sprintId);
		}
		return issueRepo.findAll();
	}
}
