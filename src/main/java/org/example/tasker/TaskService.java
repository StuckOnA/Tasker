package org.example.tasker;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

@Service
public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private int nextID = 1;

    public void addTask(String title) {
        Task task = new Task(nextID++, title);
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    private Task findTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }

        return null;
    }

    public void editTask(int id, String title) {
        Task task = findTask(id);

        if (task == null) {
            return;
        }

        task.setTitle(title.trim());
    }

    public void deleteTask(int id) {
        Task task = findTask(id);
        if (task == null) {
            return;
        }

        tasks.remove(task);
    }

    public void setCompleted(int id, boolean completed) {
        Task task = findTask(id);
        if (task == null) {
            return;
        }

        task.setCompleted(completed);
    }
}
