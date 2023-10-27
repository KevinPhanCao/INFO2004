package com.example.backend.controller.model.event;

import lombok.Data;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class EventSearchRequest {
    private Timestamp startTime;
    private Timestamp endTime;
    //我总结一下,这个searchwords就是我拿这个在数据库event里面的name，
    // description，organizationname，keyword，里面去正则匹配。
    private String searchWords;
    //然后还有个categorylist，我拿去数据库里，只有满足这个list中一个类就可以。
    private List<String> categoryls;
}
