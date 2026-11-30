package com.example.todo.service;

import com.example.todo.model.Todo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

/**
 * Part of a deliberate dependency cycle for the Sonar Architecture demo ("Tangle" issue):
 * TodoNotificationService -> TodoAuditService -> TodoNotificationService.
 */
@Service
public class TodoNotificationService {

    private static final Logger logger = LogManager.getLogger(TodoNotificationService.class);

    public void notifyOwner(Todo todo, TodoAuditService auditService) {
        logger.info("Notifying owner about todo {}", todo.getId());
        auditService.recordNotification(todo);
    }

    public void notifyAndAudit(Todo todo, TodoAuditService auditService) {
        auditService.recordChange(todo, this);
    }
}
