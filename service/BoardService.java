//package com.TaskmanagementToolB_7.service;
//
//import java.sql.Savepoint;
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.TaskmanagementToolB_7.Enum.IssueStatus;
//import com.TaskmanagementToolB_7.entity.Board;
//import com.TaskmanagementToolB_7.entity.BoardCards;
//import com.TaskmanagementToolB_7.entity.BoardColumns;
//import com.TaskmanagementToolB_7.entity.Issue;
//import com.TaskmanagementToolB_7.repository.BoardCardRepository;
//import com.TaskmanagementToolB_7.repository.BoardColumnsRepository;
//import com.TaskmanagementToolB_7.repository.BoardRepository;
//import com.TaskmanagementToolB_7.repository.IssueRepository;
//
//import jakarta.persistence.EnumType;
//
//@Service
//public class BoardService {
//
//	@Autowired
//	private BoardRepository boardRepo;
//	
//	@Autowired
//	private BoardColumnsRepository boardColumnsRepo;
//	
//	@Autowired
//	private BoardCardRepository boardCardRepo;
//	
//	@Autowired
//	private IssueRepository issueRepo;
//	
//	public Board createBoard(Board board) {
//		return boardRepo.save(board);
//		
//	}
//	
//	public Board findById(Long id){
//		return boardRepo.findById(id).orElseThrow(()->new RuntimeException("board not found"));
//	}
//	public List<BoardColumns> getColumns(Long boardId){
//		return boardColumnsRepo.findByBoardIdOrderByPositionInOrd(boardId);
//		
//	}
//	public List<BoardCards> getCardsAndColumns(Long boardId,Long columnsId){
//		return boardCardRepo.findByBoardIdAndColumnIdOrderByPositionInOrd(boardId, columnsId);
//		
//	}
//	@Transactional
//	public BoardCards addIssueToBoard(Long boardId,Long columnsId,Long issueId) {
//		Issue issue= issueRepo.findById(issueId).orElseThrow(()-> new RuntimeException("issue not found"));
//		
//		boardCardRepo.findByIssueId(issueId).ifPresent(boardCardRepo::delete);
//		
//		BoardColumns columns= boardColumnsRepo.findById(columnsId).orElseThrow(()-> new RuntimeException("column not found"));
//		if(columns.getWipLimit()!= null && columns.getWipLimit()>0) {
//			long count= boardCardRepo.countByBoardIdANDColumnsId(boardId,columnsId);
//			
//			if(count>=columns.getWipLimit()) {
//				throw new RuntimeException("wip limit reached for column:"+ columns.getName());
//				
//			}
//		}
//		List<BoardCards> existing= boardCardRepo.findByBoardIdAndColumnIdOrderByPositionInOrd(boardId, columnsId);
//		
//		int position = existing.size();
//		BoardCards cards = new BoardCards();
//		cards.setBoardId(boardId);
//		cards.setColumn(columns);
//		cards.setIssueId(issueId);
//		cards.setPositionInOrd(position);
//		boardCardRepo.save(cards);
//		
//		
////		if(columns.getStatusKey()!=null) {
//////			issue.setIssueStatus(Enum.valueOf(IssueStatus.class, columns.getStatusKey()));
////			issue.setIssueStatus(Enum.valueOf(com.TaskmanagementToolB_7.Enum.IssueStatus.class, columns.getStatusKey()));
////			issueRepo.save(issue);
////		}
//		
//		return cards;
//		}
//}
