package com.example.taskflow.dto;

public class ProjectProgressDTO {

    private int totalTasks;
    private int todo;
    private int inProgress;
    private int done;
    private double completion;

    public ProjectProgressDTO(int totalTasks, int todo, int inProgress, int done, double completion) {
        this.totalTasks = totalTasks;
        this.todo = todo;
        this.inProgress = inProgress;
        this.done = done;
        this.completion = completion;
    }

    public int getTotalTasks() {
        return totalTasks;
    }

    public int getTodo() {
        return todo;
    }

    public int getInProgress() {
        return inProgress;
    }

    public int getDone() {
        return done;
    }

    public double getCompletion() {
        return completion;
    }
}