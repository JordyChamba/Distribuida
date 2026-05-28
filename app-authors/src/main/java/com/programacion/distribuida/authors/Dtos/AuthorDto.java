package com.programacion.distribuida.authors.Dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link com.programacion.distribuida.authors.db.Author}
 */
@Value
@Builder
@AllArgsConstructor
public class AuthorDto implements Serializable {
    Integer id;
    String name;
}