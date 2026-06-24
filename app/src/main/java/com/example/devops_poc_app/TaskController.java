package com.example.devops_poc_app;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class TaskController {

    private List<String> tasks = new ArrayList<>(List.of("Deploy app", "Monitor metrics"));

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    @GetMapping("/tasks")
    public List<String> getTasks() {
        return tasks;
    }

    @PostMapping("/tasks")
    public List<String> addTask(@RequestBody String task) {
        tasks.add(task);
        return tasks;
    }
}
