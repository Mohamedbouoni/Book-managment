package org.example.bookmanagement.repository;

import org.example.bookmanagement.model.ReadingList;
import org.example.bookmanagement.model.ReadingList.ReadingListStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReadingListRepository extends JpaRepository<ReadingList, Long> {

    /**
     * Find reading lists by status
     * @param status the status (WANT_TO_READ, READING, COMPLETED)
     * @return list of reading lists with this status
     */
    List<ReadingList> findByStatus(ReadingListStatus status);

    /**
     * Find reading lists containing a specific book
     * @param bookId the ID of the book
     * @return list of reading lists containing this book
     */
    List<ReadingList> findByBooks_Id(Long bookId);
}
