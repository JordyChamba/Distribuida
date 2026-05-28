package com.programacion.distribuida.books.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {

    private String isbn;  // Cambiado de Integer a String
    private String title;
    private Double price;

    private Integer inventorySold;
    private Integer inventorySupplied;

    public List<AuthorDto> authors;  // Lista de autores asociados al libro


}