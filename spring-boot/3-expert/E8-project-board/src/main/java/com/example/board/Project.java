package com.example.board;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Version;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Version
    private long version;
    private String name;
    private int progress;
    private int activity;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "project_id")
    private List<Task> tasks = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "project_id")
    private List<Member> members = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "project_id")
    private List<Comment> comments = new ArrayList<>();

    protected Project() {
    }

    public Project(String name) {
        this.name = name;
    }

    public void addMember(String member) {
        members.add(new Member(member));
        refresh();
    }

    public void addTask(String title) {
        tasks.add(new Task(title));
        refresh();
    }

    public void completeTask(Long taskId) {
        tasks.stream().filter(task -> task.getId().equals(taskId)).findFirst().orElseThrow().complete();
        refresh();
    }

    public void addComment(String author, String text) {
        if (members.stream().noneMatch(member -> member.getName().equals(author))) {
            throw new IllegalArgumentException(author + " is not a member of the project");
        }
        comments.add(new Comment(author, text));
        refresh();
    }

    private void refresh() {
        long done = tasks.stream().filter(Task::isDone).count();
        progress = tasks.isEmpty() ? 0 : (int) (100 * done / tasks.size());
        activity = tasks.size() + comments.size() + members.size();
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getProgress() { return progress; }
    public int getActivity() { return activity; }
    public List<Task> getTasks() { return List.copyOf(tasks); }
}
