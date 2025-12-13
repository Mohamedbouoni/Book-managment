package org.example.bookmanagement.service;

import org.example.bookmanagement.dto.SeriesRequest;
import org.example.bookmanagement.model.Series;
import org.example.bookmanagement.repository.SeriesRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SeriesService {

    private final SeriesRepository seriesRepository;

    public SeriesService(SeriesRepository seriesRepository) {
        this.seriesRepository = seriesRepository;
    }

    /**
     * Create a new series
     */
    public Series createSeries(SeriesRequest request) {
        if (seriesRepository.existsByNameIgnoreCase(request.getName())) {
            throw new IllegalArgumentException("A series with this name already exists: " + request.getName());
        }

        Series series = new Series();
        series.setName(request.getName());
        series.setDescription(request.getDescription());
        series.setTotalBooks(request.getTotalBooks());

        return seriesRepository.save(series);
    }

    /**
     * Get all series (pageable)
     */
    public Page<Series> getAllSeries(Pageable pageable) {
        return seriesRepository.findAll(pageable);
    }

    /**
     * Get all series (non-pageable)
     */
    public List<Series> getAllSeries() {
        return seriesRepository.findAll();
    }

    /**
     * Get series by ID
     */
    public Series getSeriesById(Long id) {
        return seriesRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Series not found with ID: " + id));
    }

    /**
     * Update a series
     */
    @Transactional
    public Series updateSeries(Long id, SeriesRequest request) {
        Series existingSeries = getSeriesById(id);

        existingSeries.setName(request.getName());
        existingSeries.setDescription(request.getDescription());
        existingSeries.setTotalBooks(request.getTotalBooks());

        return seriesRepository.save(existingSeries);
    }

    /**
     * Delete a series
     */
    @Transactional
    public void deleteSeries(Long id) {
        if (!seriesRepository.existsById(id)) {
            throw new IllegalArgumentException("Series not found with ID: " + id);
        }
        seriesRepository.deleteById(id);
    }
}
