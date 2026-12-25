package com.example.board;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @PostMapping
    public Long create(@RequestParam String name) {
        return service.create(name);
    }

    @PostMapping("/{id}/members")
    public void addMember(@PathVariable Long id, @RequestParam String name) {
        service.addMember(id, name);
    }

    @PostMapping("/{id}/tasks")
    public void addTask(@PathVariable Long id, @RequestParam String title) {
        service.addTask(id, title);
    }

    @PostMapping("/{id}/tasks/{taskId}/completion")
    public void completeTask(@PathVariable Long id, @PathVariable Long taskId) {
        service.completeTask(id, taskId);
    }

    @PostMapping("/{id}/comments")
    public void addComment(@PathVariable Long id, @RequestParam String author, @RequestParam String text) {
        service.addComment(id, author, text);
    }
}
