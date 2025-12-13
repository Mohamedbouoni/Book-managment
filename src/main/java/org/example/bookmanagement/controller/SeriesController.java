package org.example.bookmanagement.controller;

import jakarta.validation.Valid;
import org.example.bookmanagement.dto.SeriesRequest;
import org.example.bookmanagement.model.Book;
import org.example.bookmanagement.model.Series;
import org.example.bookmanagement.service.BookService;
import org.example.bookmanagement.service.SeriesService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/series")
public class SeriesController {

    private final SeriesService seriesService;
    private final BookService bookService;

    public SeriesController(SeriesService seriesService, BookService bookService) {
        this.seriesService = seriesService;
        this.bookService = bookService;
    }

    // ✅ Get all series (Paged)
    @GetMapping
    public Page<Series> getAllSeries(@PageableDefault(size = 10) Pageable pageable) {
        return seriesService.getAllSeries(pageable);
    }

    // ✅ Get all series (Non-paged)
    @GetMapping("/all")
    public List<Series> getAllSeriesList() {
        return seriesService.getAllSeries();
    }

    // ✅ Get series by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getSeriesById(@PathVariable Long id) {
        try {
            Series series = seriesService.getSeriesById(id);
            return ResponseEntity.ok(series);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Create a new series
    @PostMapping
    public ResponseEntity<?> createSeries(@Valid @RequestBody SeriesRequest request) {
        try {
            Series createdSeries = seriesService.createSeries(request);
            return ResponseEntity.ok(createdSeries);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Update a series
    @PutMapping("/{id}")
    public ResponseEntity<?> updateSeries(@PathVariable Long id, @Valid @RequestBody SeriesRequest request) {
        try {
            Series updatedSeries = seriesService.updateSeries(id, request);
            return ResponseEntity.ok(updatedSeries);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Delete a series
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSeries(@PathVariable Long id) {
        try {
            seriesService.deleteSeries(id);
            return ResponseEntity.ok("Series deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
