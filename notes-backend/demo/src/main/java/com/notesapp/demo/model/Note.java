package com.notesapp.demo.model;

import jakarta.persistence.*;



@Entity
@Table(name = "note")
public class Note {

    public Note() {
        this.favorite = false;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String title;
    private String content;

    @Column
    private String color;

    @Column
    private Boolean favorite = false;
    // ✅ GETTERS & SETTERS

//    public Long getId() {
//        return id;
//    }
public Long getId() {
    return id;
}
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Boolean getFavorite() {
        return favorite == null ? false : favorite;
    }

    public void setFavorite(Boolean favorite) {
        this.favorite = favorite;
    }
}