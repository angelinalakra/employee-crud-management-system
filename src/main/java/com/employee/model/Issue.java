
package com.employee.model;

public class Issue {

    private int issueId;
    private int employeeId;
    private String issueDescription;
    private String priority;
    private String status;

    public Issue(int issueId, int employeeId,
                 String issueDescription, String priority,
                 String status) {
        this.issueId = issueId;
        this.employeeId = employeeId;
        this.issueDescription = issueDescription;
        this.priority = priority;
        this.status = status;
    }

    public int getIssueId() {
        return issueId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }
}

