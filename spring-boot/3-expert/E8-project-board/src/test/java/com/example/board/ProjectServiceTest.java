package com.example.board;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProjectServiceTest {

    @Autowired
    private ProjectService service;
    @Autowired
    private ProjectRepository projects;

    @Test
    void tracksActivity() {
        Long id = service.create("Website");
        service.addMember(id, "alice");
        service.addTask(id, "Home page");
        service.addComment(id, "alice", "On it");

        assertThat(projects.findById(id).orElseThrow().getActivity()).isEqualTo(3);
    }

    @Test
    void onlyMembersCanComment() {
        Long id = service.create("Mobile app");

        assertThatThrownBy(() -> service.addComment(id, "mallory", "Hi"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
