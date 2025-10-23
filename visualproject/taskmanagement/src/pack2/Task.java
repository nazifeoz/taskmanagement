package pack2;

import java.util.Date;

public class Task {
    private int taskNumber;
    private int userId;
    private String title;
    private String description;
    private String status;
    private Date createdAt;
    
    public Task() {
        this.createdAt = new Date();
    }
    
    public Task(int taskNumber, int userId, String title, String description, String status) {
        this.taskNumber = taskNumber;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = new Date();
    }
    
    // Getters and Setters
    public int getTaskNumber() {
        return taskNumber;
    }
    
    public void setTaskNumber(int taskNumber) {
        this.taskNumber = taskNumber;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Date getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    
    @Override
    public String toString() {
        return "Task [taskNumber=" + taskNumber + ", title=" + title + ", status=" + status + "]";
    }
} 