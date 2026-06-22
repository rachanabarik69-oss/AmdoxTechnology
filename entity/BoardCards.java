package com.TaskmanagementToolB_7.entity;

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
//@Table(name="board_cards",indexes= {@Index(columnList = "board_Id,column_Id,posiotionInOrd")})
@Table(
	    name="board_cards",
	    indexes = {
	        @Index(columnList = "board_id,column_id,position_in_ord")
	    }
	)

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardCards {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="column_Id")
	private BoardColumns column;
	
	private Long issueId;
	private Long boardId;
	
//	private Integer position_in_ord;
	@Column(name = "position_in_ord")
	private Integer positionInOrd;
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public BoardColumns getColumn() {
		return column;
	}

	public void setColumn(BoardColumns column) {
		this.column = column;
	}

	public Long getIssueId() {
		return issueId;
	}

	public void setIssueId(Long issueId) {
		this.issueId = issueId;
	}

	public Long getBoardId() {
		return boardId;
	}

	public void setBoardId(Long boardId) {
		this.boardId = boardId;
	}

	public Integer getPositionInOrd() {
		return positionInOrd;
	}

	public void setPositionInOrd(Integer positionInOrd) {
		this.positionInOrd = positionInOrd;
	}

//	public Integer getposition_in_ord() {
//		return position_in_ord;
//	}
//
//	public void setposition_in_ord(Integer positionInOrd) {
//		this.position_in_ord = positionInOrd;
//	}
	
	
	
}
