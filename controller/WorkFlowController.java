package com.TaskmanagementToolB_7.controller;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.TaskmanagementToolB_7.Enum.IssueStatus;
import com.TaskmanagementToolB_7.Enum.Role;
import com.TaskmanagementToolB_7.entity.WorkFlow;
import com.TaskmanagementToolB_7.service.WorkFlowService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/work_flows")
@RequiredArgsConstructor

public class WorkFlowController {


	@Autowired
	private WorkFlowService workflowService;
	
	
	@PostMapping("/create")
	public ResponseEntity<WorkFlow>createWorkFlow(@RequestBody WorkFlow workflow){
		return ResponseEntity.ok(workflowService.createWorkFlow(workflow));
		
		
		
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<WorkFlow>>getAllWorkFlow(){
		return ResponseEntity.ok(workflowService.listAllWork());
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<WorkFlow>getWorkByWorkFlowId(@PathVariable Long id){
		return ResponseEntity.ok(workflowService.getByWorkId(id));
		
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<WorkFlow>update(@PathVariable Long id,@RequestBody WorkFlow update){
		return ResponseEntity.ok(workflowService.updateWorkFlow(id, update));
		
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String>deleteWorkFlow(@PathVariable Long id){
		workflowService.deleteWork(id);
		return ResponseEntity.ok("work deleted");
	}
	
	@PostMapping("/transaction/{id}")
	public ResponseEntity<Boolean> allowedTransaction(@PathVariable Long id,
			                                                          @RequestParam IssueStatus from,
			                                                          @RequestBody Set<Role>userRole){
		return ResponseEntity.ok(workflowService.isTransactionsAllowed(id, from, from, userRole));
	}

	@PostMapping("/validate-transaction/{id}")
	public ResponseEntity<Boolean>validateTransactions(@PathVariable Long id,@RequestParam IssueStatus from,
			                                                 @RequestParam IssueStatus to,@RequestBody Set<Role>userRole){
		boolean allowed=workflowService.isTransactionsAllowed(id, from, to, userRole);
		return ResponseEntity.ok(allowed);
	}

}
