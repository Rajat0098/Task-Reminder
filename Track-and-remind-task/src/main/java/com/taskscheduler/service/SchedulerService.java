package com.taskscheduler.service;

import com.taskscheduler.model.Task;
import com.taskscheduler.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class SchedulerService {

    private final TaskRepository taskRepository;

    public SchedulerService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void generateSchedule() {
        List<Task> tasks = taskRepository.findAll();
        tasks.stream()
            .filter(task -> !task.isCompleted())
            .sorted(Comparator.comparingInt(Task::getPriority)
                .thenComparing(Task::getDeadline))
            .forEach(task -> {
                System.out.println("Task: " + task.getTitle() + " | Deadline: " + task.getDeadline());
            });
    }
}