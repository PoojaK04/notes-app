//package com.notesapp.demo.service;
//
//import com.notesapp.demo.model.Note;
//import com.notesapp.demo.repository.NoteRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class NoteService {
//
//    private final NoteRepository repository;
//
//    // Constructor Injection
//    public NoteService(NoteRepository repository) {
//        this.repository = repository;
//    }
//
//    // GET ALL
//    public List<Note> getAllNotes() {
//        return repository.findAll();
//    }
//
//    // SAVE
//    public Note saveNote(Note note) {
//        return repository.save(note);
//    }
//
//    // GET BY ID
//    public Note getNoteById(Long id) {
//        return repository.findById(id).orElse(null);
//    }
//
//public Note updateNote(Long id, Note note) {
//
//    Note existing = repository.findById(id).orElseThrow(() ->
//            new RuntimeException("Note not found with id " + id)
//    );
//
//    // ✅ Always update content if present
//    if (note.getContent() != null) {
//        existing.setContent(note.getContent());
//    }
//
//    // ✅ Always update title if present
//    if (note.getTitle() != null) {
//        existing.setTitle(note.getTitle());
//    }
//
//    // ✅ FIX: handle favorite safely
//    if (note.getFavorite() != null) {
//        existing.setFavorite(note.getFavorite());
//    }
//    // ✅ handle color safely
//    if (note.getColor() != null) {
//        existing.setColor(note.getColor());
//    }
//
//    return repository.save(existing);
//}}
//
//// DELETE
//public void deleteNote(Long id) {
//
//    Note existing = repository.findById(id).orElseThrow(() ->
//            new RuntimeException("Note not found with id " + id)
//    );
//
//    repository.delete(existing);
//}
package com.notesapp.demo.service;

import com.notesapp.demo.model.Note;
import com.notesapp.demo.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository repository;

    // Constructor
    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<Note> getAllNotes() {
        return repository.findAll();
    }

    // SAVE
    public Note saveNote(Note note) {
        return repository.save(note);
    }

    // GET BY ID
    public Note getNoteById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public Note updateNote(Long id, Note note) {

        Note existing = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Note not found with id " + id)
        );

        if (note.getContent() != null) {
            existing.setContent(note.getContent());
        }

        if (note.getTitle() != null) {
            existing.setTitle(note.getTitle());
        }

        if (note.getFavorite() != null) {
            existing.setFavorite(note.getFavorite());
        }

        if (note.getColor() != null) {
            existing.setColor(note.getColor());
        }

        return repository.save(existing);
    }

    // ✅ DELETE (NOW INSIDE CLASS)
    public void deleteNote(Long id) {

        Note existing = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Note not found with id " + id)
        );

        repository.delete(existing);
    }
}