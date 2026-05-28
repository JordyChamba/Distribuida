package com.programacion.distribuida.books.db;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "books")
@Getter
@Setter
@ToString(exclude = { "inventory"})
public class Book {

    @Id
    @Column(length = 255)
    private String isbn;

    @Column(length = 255)
    private String title;

    private Double price;

    @Version
    private Integer version;

    @OneToOne(mappedBy = "book")
    @JsonbTransient  // Excluye de la serialización JSON para evitar recursión
    private Inventory inventory;

}
