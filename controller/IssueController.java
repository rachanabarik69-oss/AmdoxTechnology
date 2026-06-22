package com.TaskmanagementToolB_7.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.TaskmanagementToolB_7.entity.Issue;
import com.TaskmanagementToolB_7.entity.IssueComment;
import com.TaskmanagementToolB_7.entity.Sprint;
import com.TaskmanagementToolB_7.service.IssueService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/issues")
@RequiredArgsConstructor

public class IssueController {

	@Autowired
	private IssueService issueService;
	
	@PostMapping("/create")
	public ResponseEntity<String> createIssue(@RequestBody Issue issue){
		issueService.createIssue(issue);
		return ResponseEntity.ok("Task Got Created");
		
	}
	
//	@GetMapping("/{assigneeEmail}")
	@GetMapping("/assignee/{userEmail}")
	public ResponseEntity<List<Issue>> getIssueByAssigneedEmail(@PathVariable String userEmail){
		return ResponseEntity.ok(issueService.findIssueByAssineeEmail(userEmail));
		
	}
	
//	@GetMapping("{id}")
	@GetMapping("/id/{id}")
	public ResponseEntity<Issue>getIssueById(@PathVariable Long id){
		return ResponseEntity.ok(issueService.findIssueById(id));
		
	}
	
//	@PutMapping("/{id}/status")
//	public ResponseEntity<IssueComment>addComeents(@PathVariable Long issueId, String authorEmail, String body){
//		return ResponseEntity.ok(issueService.addComment(issueId, authorEmail, body));
//		
//	}
	@PutMapping("/{issueId}/status")
	public ResponseEntity<IssueComment> addComeents(
	        @PathVariable Long issueId,
	        @RequestParam String authorEmail,
	        @RequestParam String body){

	    return ResponseEntity.ok(
	            issueService.addComment(issueId, authorEmail, body));
	}
	
	@PostMapping("/sprint")
	public ResponseEntity<String> getIssueBySprint(@RequestBody Sprint sprint){
		issueService.createSprint(sprint);		
		return ResponseEntity.ok("Sprint Got Generated");
		
	}
	
	@GetMapping("/sprint/{sprintId}")
	public ResponseEntity<List<Issue>>getIssueBySprint1(@PathVariable Long sprintId){
		return ResponseEntity.ok(issueService.findIssueBySprint(sprintId));
		
	}
	
	@PostMapping("/search")
	public ResponseEntity<List<Issue>>search(@RequestBody Map<String, String> filters){
		return ResponseEntity.ok(issueService.search(filters));
		
	}
	
	
	
}
