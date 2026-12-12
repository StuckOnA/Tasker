package org.example.tasker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/tasks")
    public String showTasks(Model model) {
        model.addAttribute("tasks", taskService.getTasks());
        return "tasks";
    }

    @PostMapping("/tasks")
    public String addTask(@RequestParam String title) {
        taskService.addTask(title);
        return "redirect:/tasks";
    }

    @PostMapping("/tasks/{id}/edit")
    public String editTask(@PathVariable int id, @RequestParam String title) {
        taskService.editTask(id, title);
        return "redirect:/tasks";
    }


    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable int id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }


    @PostMapping("/tasks/{id}/complete")
    public String setCompleted(@PathVariable int id, @RequestParam boolean completed) {
        taskService.setCompleted(id, completed);
        return "redirect:/tasks";
    }
}
