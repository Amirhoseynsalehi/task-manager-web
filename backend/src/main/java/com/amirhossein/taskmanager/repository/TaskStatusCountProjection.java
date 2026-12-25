package com.amirhossein.taskmanager.repository;

import com.amirhossein.taskmanager.model.TaskStatus;

public interface TaskStatusCountProjection {
    TaskStatus getStatus();

    Long getTaskCount();
}
