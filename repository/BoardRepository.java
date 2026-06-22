package com.TaskmanagementToolB_7.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementToolB_7.entity.Board;


@Repository
public interface BoardRepository extends JpaRepository<Board,Long>{

	Optional<Board> findByProjectKey(String projectKey);
}
