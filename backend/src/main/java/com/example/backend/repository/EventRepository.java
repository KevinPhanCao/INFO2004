package com.example.backend.repository;

import com.example.backend.entity.Participation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.entity.Event;

import java.util.List;

@Transactional(readOnly = true)
public interface EventRepository extends JpaRepository<Event, Long>, JpaSpecificationExecutor<Event> {


    Page<Event> findByKeywordContainsOrderByStartTimeDesc(String keyword, Pageable pageable);


    @Query(value =
            "SELECT * " +
                    "FROM event " +
                    "WHERE category_id = ?1 " +
                    "ORDER BY start_time DESC, id DESC " +
                    "LIMIT 3",
            nativeQuery = true)
    List<Event> findTop3ByCategoryOrderByStartTimeDesc(Long categoryId);

    // 分页查询并按参与人数排序
    @Query("SELECT e FROM Event e ORDER BY SIZE(e.participations) DESC")
    Page<Event> findAllByOrderByParticipationsSizeDesc(Pageable pageable);

    List<Event> findAllByUser_Id(Long publisherId);

    List<Event> findAllByUser_IdOrderBy_IdDesc(Long publisherId);


}
