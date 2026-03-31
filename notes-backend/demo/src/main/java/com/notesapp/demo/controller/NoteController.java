package com.notesapp.demo.controller;

import com.notesapp.demo.model.Note;
//import com.notesapp.demo.repository.NoteRepository;
import com.notesapp.demo.service.NoteService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/notes")
public class NoteController {

    private final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    public List<Note> getNotes() {
        return service.getAllNotes();
    }

    // ADD
    @PostMapping
    public Note addNote(@RequestBody Note note) {
        return service.saveNote(note);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Note getNoteById(@PathVariable Long id) {
        return service.getNoteById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Note updateNote(@PathVariable Long id, @RequestBody Note note) {
        return service.updateNote(id, note);
    }

    // 🔥 DELETE (FINAL FIXED VERSION)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNote(@PathVariable Long id) {
        try {
            service.deleteNote(id);
            return ResponseEntity.ok("Deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting note: " + e.getMessage());
        }
    }
}