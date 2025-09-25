package com.taskscheduler.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private int priority; // 1 = High, 2 = Medium, 3 = Low

    private LocalDateTime deadline;

    private boolean completed;
}
