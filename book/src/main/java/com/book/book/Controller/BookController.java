package com.book.book.Controller;

import com.book.book.model.Book;
import com.book.book.services.BookServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
    private final BookServices bookServices;

    //Get All Books API
    @GetMapping
    public List<Book> getAllBooks(){
        return bookServices.getAllBooks();
    }

    //Get books by Id
    @GetMapping("/{id}")
    public ResponseEntity<?> getBooksById(@PathVariable Long id){
        Book book = bookServices.getAllBooksById(id);

        if (book == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Record with Id " + id + " not found");
        }
        return ResponseEntity.ok(book);
    }

    //Post book info
    @PostMapping
    public ResponseEntity<?> createBooks(@RequestBody Book book){
        Book savedBooks = bookServices.createBooks(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBooks);
    }

    //Put Method to edit info
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBooks(@PathVariable Long id,@RequestBody Book updatedData){
        try{
            Book update = bookServices.updateBooks(id,updatedData);
            return ResponseEntity.ok(update);
        }
        catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    //Delete Books
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        boolean deleted = bookServices.deleteBooks(id);
        if(deleted){
            return ResponseEntity.ok("Book Deleted");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book record with Id " + id + " Not found");
        }
    }

    //Get Total Pages
    @GetMapping("/totalPages")
    public ResponseEntity<Map<String, Integer>> getTotalPages(){
        Map<String, Integer> totalPages = bookServices.getTotalPages();
        return ResponseEntity.ok(totalPages);
    }

    //Search by Category
    @GetMapping("/search")
    public ResponseEntity<?> getBooksbyCategory(@RequestParam (name = "category", required = true)String categoryName){
        if(categoryName.trim().isEmpty()){
            return ResponseEntity.badRequest().body("Category parameter cannot be empty");
        }
        List<Book> filterbooks = bookServices.findBooksbyCategory(categoryName);
        return ResponseEntity.ok(filterbooks);
    }
}