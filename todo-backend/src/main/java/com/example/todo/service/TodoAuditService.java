package com.example.todo.service;

import com.example.todo.model.Todo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

/**
 * Part of a deliberate dependency cycle for the Sonar Architecture demo ("Tangle" issue):
 * TodoAuditService -> TodoNotificationService -> TodoAuditService.
 */
@Service
public class TodoAuditService {

    private static final Logger logger = LogManager.getLogger(TodoAuditService.class);

    public void recordChange(Todo todo, TodoNotificationService notificationService) {
        logger.info("Audit: todo {} changed", todo.getId());
        notificationService.notifyOwner(todo, this);
    }

    public void recordNotification(Todo todo) {
        logger.info("Audit: notification sent for todo {}", todo.getId());
    }
}
