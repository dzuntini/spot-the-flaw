package com.example.board;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projects;

    public ProjectService(ProjectRepository projects) {
        this.projects = projects;
    }

    public Long create(String name) {
        return projects.save(new Project(name)).getId();
    }

    public void addMember(Long projectId, String name) {
        projects.findById(projectId).orElseThrow().addMember(name);
    }

    public void addTask(Long projectId, String title) {
        projects.findById(projectId).orElseThrow().addTask(title);
    }

    public void completeTask(Long projectId, Long taskId) {
        projects.findById(projectId).orElseThrow().completeTask(taskId);
    }

    public void addComment(Long projectId, String author, String text) {
        projects.findById(projectId).orElseThrow().addComment(author, text);
    }
}
