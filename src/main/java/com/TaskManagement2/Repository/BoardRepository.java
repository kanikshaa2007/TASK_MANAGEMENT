package com.TaskManagement2.Repository;

import com.TaskManagement2.Entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
    Optional<Board> findByProjectKey(String projectKey); // Fixed typo from 'findByProjeectKey'
}
