package com.lmshare.server.service;

import com.lmshare.server.model.Note;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NoteService {

    private final List<Note> notes = new ArrayList<>();

    public Note saveNote(Note note) {
        notes.add(note);
        return note;
    }

    public List<Note> getAllNotes() {
        return notes;
    }

    public void deleteNote(String id) {
        notes.removeIf(note -> note.getId().equals(id));
    }
}