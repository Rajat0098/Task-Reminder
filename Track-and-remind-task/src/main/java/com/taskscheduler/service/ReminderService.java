package com.taskscheduler.service;

import com.taskscheduler.model.Task;
import com.taskscheduler.repository.TaskRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReminderService {

    private final TaskRepository taskRepository;
    private final EmailService emailService;

    public ReminderService(TaskRepository taskRepository, EmailService emailService) {
        this.taskRepository = taskRepository;
        this.emailService = emailService;
    }

    @Scheduled(fixedRate = 60000)  // Runs every 1 minute
    public void sendTaskReminders() {
        LocalDateTime now = LocalDateTime.now();
        List<Task> tasks = taskRepository.findAll();

        System.out.println("🔍 Checking tasks at: " + now);
        System.out.println("Total tasks found: " + tasks.size());

        boolean reminderSent = false;

        for (Task task : tasks) {
            System.out.println("➡️ Checking Task: " + task.getTitle() + " | Completed: " + task.isCompleted() + " | Deadline: " + task.getDeadline());

            if (!task.isCompleted() &&
                task.getDeadline() != null &&
                task.getDeadline().isAfter(now) &&
                task.getDeadline().isBefore(now.plusMinutes(30))) {

                String subject = "⏰ Reminder: Task '" + task.getTitle() + "' is due soon!";
                String body = "Task Details:\n\n" +
                              "Title: " + task.getTitle() + "\n" +
                              "Description: " + task.getDescription() + "\n" +
                              "Deadline: " + task.getDeadline() + "\n\n" +
                              "Please complete it on time.";

                // Send Email
                emailService.sendReminderEmail("rajat75906@gmail.com", subject, body);

                System.out.println("✅ Email Reminder Sent for Task: " + task.getTitle() + " (Due at " + task.getDeadline() + ")");
                reminderSent = true;
            }
        }

        if (!reminderSent) {
            System.out.println("❌ No pending tasks in the next 30 minutes.");
        }
    }
}
