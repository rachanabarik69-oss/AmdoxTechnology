package com.TaskmanagementToolB_7.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementToolB_7.entity.BoardCards;

@Repository

public interface BoardCardRepository extends JpaRepository<BoardCards, Long>{
//	List<BoardCards> findByBoardIdAndColumnIdOrderByPositionInOrd(
//	        Long boardId,
//	        Long columnId
//	);
	List<BoardCards> findByBoardIdAndColumnIdOrderByPositionInOrd(
	        Long boardId,
	        Long columnId
	);
	Optional<BoardCards> findByIssueId(Long issueId);

}
