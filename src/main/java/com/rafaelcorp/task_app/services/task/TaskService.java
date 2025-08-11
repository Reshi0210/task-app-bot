package com.rafaelcorp.task_app.services.task;

import com.rafaelcorp.task_app.services.dto.TaskDTO;

public interface TaskService {

    void consumeTask(TaskDTO dto) throws Exception;
}
