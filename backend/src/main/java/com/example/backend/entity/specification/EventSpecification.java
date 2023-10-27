package com.example.backend.entity.specification;

import com.example.backend.entity.Event;
import com.example.backend.entity.EventCategory;
import com.example.backend.entity.Organization;
import com.example.backend.entity.User;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import java.sql.Timestamp;
import java.util.List;

public class EventSpecification {

    public static Specification<Event> hasSearchWords(String searchWords) {
        System.out.println("Search Words: " + searchWords);
        return (root, query, cb) -> {
            Join<Event, User> userJoin = root.join("user", JoinType.LEFT);
            Join<User, Organization> organizationJoin = userJoin.join("organization", JoinType.LEFT);



            return cb.or(
                    cb.like(cb.upper(root.get("name")), "%" + searchWords.toUpperCase() + "%"),
                    cb.like(cb.upper(root.get("description")), "%" + searchWords.toUpperCase() + "%"),
                    cb.like(cb.upper(organizationJoin.get("name")), "%" + searchWords.toUpperCase() + "%"),
                    cb.like(cb.upper(root.get("keyword")), "%" + searchWords.toUpperCase() + "%")
            );
        };
    }

    public static Specification<Event> inCategories(List<String> categoryNames) {
        return (root, query, cb) -> {
            // Join with EventCategory
            Join<Event, EventCategory> categoryJoin = root.join("category");

            return categoryJoin.get("name").in(categoryNames);
        };
    }

    public static Specification<Event> betweenTimestamps(Timestamp start, Timestamp end) {
        return (root, query, cb) -> {
            return cb.between(root.get("start_time"), start, end);
        };
    }
}

