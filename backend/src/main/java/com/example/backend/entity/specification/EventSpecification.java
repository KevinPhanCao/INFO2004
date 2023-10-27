package com.example.backend.entity.specification;

import com.example.backend.entity.Event;
import com.example.backend.entity.Organization;
import com.example.backend.entity.User;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.Join;
import java.sql.Timestamp;
import java.util.List;

public class EventSpecification {

    public static Specification<Event> hasSearchWords(String searchWords) {
        return (root, query, cb) -> {
            // Join with User
            Join<Event, User> userJoin = root.join("user");

            // Then join with Organization from User
            Join<User, Organization> organizationJoin = userJoin.join("organization");


            return cb.or(
                    cb.like(root.get("name"), "%" + searchWords + "%"),
                    cb.like(root.get("description"), "%" + searchWords + "%"),
                    cb.like(organizationJoin.get("name"), "%" + searchWords + "%"),
                    cb.like(root.get("keyword"), "%" + searchWords + "%")
            );
        };
    }

    public static Specification<Event> inCategories(List<String> categories) {
        return (root, query, cb) -> {
            return root.get("category").in(categories);
        };
    }

    public static Specification<Event> betweenTimestamps(Timestamp start, Timestamp end) {
        return (root, query, cb) -> {
            return cb.between(root.get("start_time"), start, end);
        };
    }
}

