package com.TaskmanagementToolB_7.entity;

import com.TaskmanagementToolB_7.Enum.IssueStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="board_columns",indexes = {@Index(columnList="board_Id,position_in_ord")})

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardColumns {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="board_id")
	private Board board;
	
	private String name;
	private IssueStatus statusKey;
//	private Integer position_in_ord;
	@Column(name = "position_in_ord")
	private Integer positionInOrd;
	private Integer wipLimit;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Board getBoard() {
		return board;
	}
	public void setBoard(Board board) {
		this.board = board;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public IssueStatus getStatusKey() {
		return statusKey;
	}
	public void setStatusKey(IssueStatus statusKey) {
		this.statusKey = statusKey;
	}
//	public Integer position_in_ord() {
//		return position_in_ord;
//	}
//	public void setposition_in_ord(Integer posiotionInOrd) {
//		this.position_in_ord = posiotionInOrd;
//	}
	public Integer getPositionInOrd() {
	    return positionInOrd;
	}

	public void setPositionInOrd(Integer positionInOrd) {
	    this.positionInOrd = positionInOrd;
	}
	public Integer getWipLimit() {
		return wipLimit;
	}
	public void setWipLimit(Integer wipLimit) {
		this.wipLimit = wipLimit;
	}
	
	
}
