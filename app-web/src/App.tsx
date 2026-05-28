import axios from "axios";
import { useState } from "react";

// Estructura para Autores
interface Author {
    id: number;
    name: string;
}

// 1. Creamos la interfaz basada exactamente en tu BookDto de Java
interface Book {
    isbn: string;
    title: string;
    price: number;
    inventorySold: number;
    inventorySupplied: number;
    authors: Author[]; // Lista de autores asociados al libro
}

function App() {
    const [autores, setAutores] = useState<Author[]>([]);
    // 2. Cambiamos el tipo de string[] a Book[]
    const [books, setBooks] = useState<Book[]>([]);

    const handleClick = (): void => {
        axios.get<Author[]>("http://localhost/app-authors/authors")
            .then(response => {
                setAutores(response.data);
            })
            .catch(error => {
                console.error("Error consultando autores:", error);
            });
    };

    // 3. Corregimos la petición para recibir Book[] y guardarlo en setBooks
    const handleClickBooks = (): void => {
        axios.get<Book[]>("http://localhost/app-books/books")
            .then(response => {
                setBooks(response.data); // ¡Corregido! Ahora guarda en books
            })
            .catch(error => {
                console.error("Error consultando libros:", error);
            });
    };

    return (
        <>
            <section id="center">
                <div>
                    <h1>Get started</h1>
                    <p>
                        Edit <code>src/App.tsx</code> and save to test <code>HMR</code>
                    </p>
                </div>
            </section>

            {/* Botones de consulta */}
            <button onClick={handleClick}>Consultar Autores</button>
            <button onClick={handleClickBooks} style={{ marginLeft: '10px' }}>Consultar Libros</button>

            <div style={{ display: 'flex', gap: '40px', marginTop: '20px' }}>

                {/* Sección de Autores */}
                <div>
                    <h3>Lista de Autores</h3>
                    <ul>
                        {autores.map(author => (
                            <li key={author.id}>
                                {author.name}
                            </li>
                        ))}
                    </ul>
                </div>

                {/* 4. Nueva Sección Visual para Listar los Libros */}
                <div>
                    <h3>Lista de Libros</h3>
                    <ul>
                        {books.map(book => (
                            <li key={book.isbn}>
                                <strong>{book.title}</strong> (ISBN: {book.isbn}) - ${book.price}
                                <br />
                                <small>Vendidos: {book.inventorySold} | Stock: {book.inventorySupplied}</small>
                            </li>
                        ))}
                    </ul>
                </div>

            </div>
        </>
    );
}

export default App;