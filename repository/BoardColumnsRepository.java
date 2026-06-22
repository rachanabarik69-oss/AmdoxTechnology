package com.TaskmanagementToolB_7.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementToolB_7.entity.BoardColumns;

@Repository

public interface BoardColumnsRepository extends JpaRepository<BoardColumns,Long>{

//	List<BoardColumns> 
//	findByBoardIdByPositionInOrd(Long boardId);
	List<BoardColumns> findByBoardIdOrderByPositionInOrd(Long boardId);
}
