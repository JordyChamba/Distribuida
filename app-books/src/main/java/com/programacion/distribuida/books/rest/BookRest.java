package com.programacion.distribuida.books.rest;

import com.programacion.distribuida.books.dto.AuthorDto;
import com.programacion.distribuida.books.dto.BookDto;
import com.programacion.distribuida.books.clients.AuthorRestClient;
import com.programacion.distribuida.books.db.Book;
import com.programacion.distribuida.books.repo.BookRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.util.List;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Transactional
public class BookRest {

    final BookRepository booksRepository;
    final AuthorRestClient client;

    @Inject
    public BookRest(
            BookRepository booksRepository,
            @RestClient AuthorRestClient client
    ) {
        this.booksRepository = booksRepository;
        this.client = client;
    }

    @Context
    UriInfo uriInfo;

    @GET
    public List<BookDto> findAll() {
        return booksRepository.streamAll()
                .map(book -> {
                    List<AuthorDto> authors;

                    try {
                        authors = client.findByBook(String.valueOf(book.getIsbn()));
                    } catch (Exception e) {
                        e.printStackTrace();
                        authors = List.of();
                    }

                    return BookDto.builder()
                            .isbn(String.valueOf(book.getIsbn()))
                            .title(book.getTitle())
                            .price(book.getPrice())
                            .authors(authors)
                            .inventorySold(book.getInventory() != null ? book.getInventory().getSold() : null)
                            .inventorySupplied(book.getInventory() != null ? book.getInventory().getSupplied() : null)
                            .build();
                })
                .toList();
    }

    @GET
    @Path("/{isbn}")
    public Response getByIsbn(@PathParam("isbn") String isbn) {
        return booksRepository.findByIdOptional(isbn)
                .map(book -> {
                    var authors = client.findByBook(isbn);

                    BookDto dto = BookDto.builder()
                            .isbn(String.valueOf(book.getIsbn()))
                            .title(book.getTitle())
                            .price(book.getPrice())
                            .authors(authors)
                            .inventorySold(book.getInventory() != null ? book.getInventory().getSold() : null)
                            .inventorySupplied(book.getInventory() != null ? book.getInventory().getSupplied() : null)
                            .build();

                    return Response.ok(dto).build();
                })
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @PUT
    @Path("/{isbn}")
    public Response update(@PathParam("isbn") String isbn, Book book){
        booksRepository.update(isbn, book);
        return Response.ok().build();
    }

    @POST
    public Response create(Book book) {
        booksRepository.persist(book);

        var url = uriInfo.getAbsolutePathBuilder()
                .path(String.valueOf(book.getIsbn()))
                .build();

        return Response.created(url).build();
    }


    @DELETE
    @Path("/{isbn}")
    public Response delete(@PathParam("isbn") String isbn){
        booksRepository.deleteById(isbn);
        return Response.ok().build();
    }
}
