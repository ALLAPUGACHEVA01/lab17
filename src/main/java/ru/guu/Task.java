package ru.guu;

// Одна задача. Статус хранится в данных, а цвет задаётся в View.
public class Task {
    public final int id;
    public final String title;
    public final boolean done;

    public Task(int id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }
}
