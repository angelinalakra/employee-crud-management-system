
package com.employee.model;

import java.time.LocalDate;

public class Task {

    private int taskId;
    private String title;
    private String description;
    private int employeeId;
    private String status;
    private LocalDate deadline;

    public Task(int taskId, String title, String description,
                int employeeId, String status, LocalDate deadline) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.employeeId = employeeId;
        this.status = status;
        this.deadline = deadline;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDeadline() {
        return deadline;
    }
}
