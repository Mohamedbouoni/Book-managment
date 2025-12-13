package org.example.bookmanagement.controller;

import jakarta.validation.Valid;
import org.example.bookmanagement.dto.ReadingListRequest;
import org.example.bookmanagement.model.ReadingList;
import org.example.bookmanagement.model.ReadingList.ReadingListStatus;
import org.example.bookmanagement.service.ReadingListService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reading-lists")
public class ReadingListController {

    private final ReadingListService readingListService;

    public ReadingListController(ReadingListService readingListService) {
        this.readingListService = readingListService;
    }

    // ✅ Get all reading lists (Paged)
    @GetMapping
    public Page<ReadingList> getAllReadingLists(@PageableDefault(size = 10) Pageable pageable) {
        return readingListService.getAllReadingLists(pageable);
    }

    // ✅ Get all reading lists (Non-paged)
    @GetMapping("/all")
    public List<ReadingList> getAllReadingListsList() {
        return readingListService.getAllReadingLists();
    }

    // ✅ Get reading list by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getReadingListById(@PathVariable Long id) {
        try {
            ReadingList readingList = readingListService.getReadingListById(id);
            return ResponseEntity.ok(readingList);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Get reading lists by status
    @GetMapping("/status/{status}")
    public List<ReadingList> getReadingListsByStatus(@PathVariable ReadingListStatus status) {
        return readingListService.getReadingListsByStatus(status);
    }

    // ✅ Create a new reading list
    @PostMapping
    public ResponseEntity<?> createReadingList(@Valid @RequestBody ReadingListRequest request) {
        try {
            ReadingList createdList = readingListService.createReadingList(request);
            return ResponseEntity.ok(createdList);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Update a reading list
    @PutMapping("/{id}")
    public ResponseEntity<?> updateReadingList(@PathVariable Long id, @Valid @RequestBody ReadingListRequest request) {
        try {
            ReadingList updatedList = readingListService.updateReadingList(id, request);
            return ResponseEntity.ok(updatedList);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Delete a reading list
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReadingList(@PathVariable Long id) {
        try {
            readingListService.deleteReadingList(id);
            return ResponseEntity.ok("Reading list deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Add a book to a reading list
    @PostMapping("/{listId}/books/{bookId}")
    public ResponseEntity<?> addBookToList(@PathVariable Long listId, @PathVariable Long bookId) {
        try {
            ReadingList updatedList = readingListService.addBookToList(listId, bookId);
            return ResponseEntity.ok(updatedList);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Remove a book from a reading list
    @DeleteMapping("/{listId}/books/{bookId}")
    public ResponseEntity<?> removeBookFromList(@PathVariable Long listId, @PathVariable Long bookId) {
        try {
            ReadingList updatedList = readingListService.removeBookFromList(listId, bookId);
            return ResponseEntity.ok(updatedList);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
