package com.book.book.service;

import com.book.book.services.BookServices;
import com.book.book.model.Book;
import com.book.book.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BookServiceTest {
    @Test
    void testGetAllBooks() {
        BookRepository repo = mock(BookRepository.class);

        when(repo.findByDeletedFalse()).thenReturn(
                List.of(new Book(1L, "ABC", "John", 100, "history", false))
        );

        BookServices service = new BookServices(repo);
        List<Book> books = service.getAllBooks();

        assertEquals(1, books.size());
        assertEquals("ABC", books.get(0).getTitle());
    }

    @Test
    void testGetAllBooksById() {
        // Arrange (Mock Repo)
        BookRepository repo = mock(BookRepository.class);

        Book book = new Book(1L, "Arcade", "James", 500, "Fantasy", false);

        when(repo.findByIdAndDeletedFalse(1L)).thenReturn(Optional.of(book));

        BookServices service = new BookServices(repo);

        // Act
        Book result = service.getAllBooksById(1L);

        // Assert
        assertNotNull(result);
        assertEquals("Arcade", result.getTitle());
    }

    @Test
    void testDeleteBook_softDelete() {
        BookRepository repo = mock(BookRepository.class);

        Book book = new Book(1L, "ABC", "John", 100, "History", false);
        when(repo.findById(1L)).thenReturn(Optional.of(book));

        BookServices service = new BookServices(repo);

        boolean result = service.deleteBooks(1L);

        assertTrue(result);
        assertTrue(book.isDeleted());
        verify(repo).save(book);
    }

}
