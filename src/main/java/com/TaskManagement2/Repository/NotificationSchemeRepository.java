package com.TaskManagement2.Repository;


import com.TaskManagement2.Entity.NotificationScheme;
import com.TaskManagement2.Enum.NotificationEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NotificationSchemeRepository extends JpaRepository<NotificationScheme, Long> {
    Optional<NotificationScheme> findByProjectIdAndEventType(Long projectId, NotificationEvent eventType);
}