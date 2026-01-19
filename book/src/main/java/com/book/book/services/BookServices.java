package com.book.book.services;

import com.book.book.model.Book;
import com.book.book.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookServices {
    private final BookRepository bookRepository;

    //Get All books
    public List<Book> getAllBooks(){
            return bookRepository.findByDeletedFalse();
    }

    //Get books by Id
    public Book getAllBooksById(Long id){
        return bookRepository.findByIdAndDeletedFalse(id).orElse(null);
    }

    //Post books
    public Book createBooks(Book book){
        return bookRepository.save(book);
    }

    //Update books
    public Book updateBooks(Long id, Book updateBooks){
        return bookRepository.findById(id)
                .map(existing -> {
                    existing.setTitle(updateBooks.getTitle());
                    existing.setAuthor(updateBooks.getAuthor());
                    existing.setCategory(updateBooks.getCategory());
                    existing.setPages(updateBooks.getPages());
                    return bookRepository.save(existing);
                })
                .orElseThrow(() -> new IllegalArgumentException("Record with Id " + id + " not found"));
    }

    //Delete books
    public boolean deleteBooks(Long id){
        return bookRepository.findById(id)
                .map(book -> {
                    book.setDeleted(true);
                    bookRepository.save(book);
                    return true;
                })
                .orElse(false);
    }

    //totalPages
    public Map<String,Integer> getTotalPages(){
        List<Book> all = bookRepository.findByDeletedFalse();

        int totalPages = all.stream().mapToInt(Book::getPages).sum();

        Map<String, Integer> pages = new LinkedHashMap<>();
        pages.put("totalPages",totalPages);

        return pages;
    }

    //Search By Category
    public List<Book> findBooksbyCategory(String categoryName){
        if(categoryName == null || categoryName.trim().isEmpty()){
            throw new IllegalArgumentException("Category Name cannot be null or empty");
        }
        return bookRepository.findByCategoryIgnoreCasAndDeletedFalse(categoryName);
    }
}
