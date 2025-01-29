package model;

public class Task {
    String date;
    String note;
    Boolean completed;
    static int taskPos = -1;

    public Task(String date, String note, Boolean completed) {
        this.date = date;
        this.note = note;
        this.completed = completed;
        taskPos++;
    }

    // MODIFIES: this
    // EFFECTS: changes date of this to date
    public void changeDate(String date) {
        this.date = date;
    }

    // MODIFIES: this
    // EFFECTS: changes note of this to note
    public void changeNote(String note) {
        this.note = note;
    }

    // MODIFIES: this
    // EFFECTS: changes task completion status of this
    public void changeStatus(Boolean completed) {
        this.completed = completed;
    }

    public String getDate() {
        return this.date;
    }

    public String getNote() {
        return this.note;
    }

    public Boolean getCompleted() {
        return this.completed;
    }

    public int getCurrPos() {
        return taskPos;
    }
}
