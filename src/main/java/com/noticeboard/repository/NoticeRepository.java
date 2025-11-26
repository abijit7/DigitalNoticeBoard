package com.noticeboard.repository;
import com.noticeboard.model.Notice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoticeRepository extends JpaRepository<Notice, Long> {
    List<Notice> findByCategory(String category);
    List<Notice> findAllByOrderByPostedDateDesc();
}