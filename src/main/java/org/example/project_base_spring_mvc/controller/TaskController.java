package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    List<TaskItem> list = new ArrayList<>();
    public TaskController() {
        TaskItem t1 = new TaskItem();
        t1.setId("1");
        t1.setTitle("Lam bai java");
        t1.setDeadline(LocalDate.now().plusDays(2));
        t1.setPriority("HIGH");
        list.add(t1);
    }
    @GetMapping
    public String showList(Model model) {
        model.addAttribute("tasks", list);
        return "task-list";
    }
    // hien thi form
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }
    @PostMapping("/add")
    public String addTask(@Valid @ModelAttribute("taskItem") TaskItem task,
    BindingResult result,
    Model model) {
        if (result.hasErrors()) {
            return "task-form"; // quay lai form, giu dulieu
        }
        list.add(task);
        return "redirect:/tasks";
    }
}
