package com.programacion.distribuida.authors.db;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Embeddable
@Getter
@Setter
@ToString
public class BookAuthortId {
    @Column(name = "books_isbn")
    private String isbn;
    @Column(name = "authors_id")
    private Integer authorId;
}
