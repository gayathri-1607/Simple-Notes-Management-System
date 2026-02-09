package com.example.notes.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.notes.model.Note;
import com.example.notes.repository.NoteRepository;

@Service
public class NoteService {

    private final NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    public List<Note> getAllNotes() {
        return repository.findAll();
    }

    public Note addNote(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Note cannot be empty");
        }
        return repository.save(new Note(content));
    }

    public void deleteNote(Long id) {
        repository.deleteById(id);
    }
}
