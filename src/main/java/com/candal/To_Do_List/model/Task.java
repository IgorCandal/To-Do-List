package com.candal.To_Do_List.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private boolean done;

    public Long getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public void setDone(boolean done) {
        this.done = done;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public boolean isDone(){
        return done;
    }
}
