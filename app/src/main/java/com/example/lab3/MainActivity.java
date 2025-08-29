package com.example.lab3;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MainActivity {
    public static void main(String[] args) {
        User user = new User("student01");

        Note note1 = new Note("Meeting Notes", "Discuss project requirements and timeline.");
        Note note2 = new Note("Shopping List", "Milk, Eggs, Bread, Coffee, Apples.");

        user.addNote(note1);
        user.addNote(note2);

        System.out.println("User: " + user.getUsername());
        user.printAllNotes();
    }
}

class Note {
    private String title;
    private String content;
    private LocalDateTime createdDate;

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            this.createdDate =  LocalDateTime.now();
        }
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    // Add this method
    public String getSummary() {
        // Example: Return the title and the first 20 characters of the content
        if (content.length() > 20) {
            return title + ": " + content.substring(0, 20) + "...";
        } else {
            return title + ": " + content;
        }
    }
}

class User {
    private String username;
    private ArrayList<Note> notes;

    public User(String username) {
        this.username = username;
        this.notes = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public void addNote(Note note) {
        notes.add(note);
    }

    public void printAllNotes() {
        for (Note note : notes) {
            System.out.println("JANJIRA");
            System.out.println(note.getSummary());
        }
    }
}
