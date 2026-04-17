package org.example.project_base_spring_mvc.model;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class TaskItem {
    private String id;
    @NotBlank (message = "Ten cong viec khong duoc de trong")
    @Size (min = 5, message = "Toi thieu 5 ky tu")
    private String title;

    @NotNull(message = "Deadline khong duoc de trong")
    @Future(message = "Deadline phai la ngay tuong lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deadline;

    @Pattern(regexp = "HIGH/MEDIUM/LOW", message = "Priority phai la HIGH, MEDIUM hoac LOW")
    private String priority;

    //getter setter
    public String getId() {return id;}
    public void setId(String id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public LocalDate getDeadline() {return deadline;}
    public void setDeadline(LocalDate deadline) {this.deadline = deadline;}

    public String getPriority() {return priority;}
    public void setPriority(String priority) {this.priority = priority;}
}
