    package com.example.backend.controller.model.event;

    import java.sql.Timestamp;
    import java.time.LocalDateTime;
    import java.util.List;

    import javax.validation.constraints.NotEmpty;
    import javax.validation.constraints.NotNull;

    import org.springframework.format.annotation.DateTimeFormat;

    import com.fasterxml.jackson.annotation.JsonFormat;

    import lombok.Data;
    import org.springframework.web.multipart.MultipartFile;


    @Data
    public class EventRequestVO {
        private Long id;//update 时 会传入
        @NotEmpty(message = "name should not be empty")
        private String name;
        @NotEmpty(message = "description should not be empty")
        private String description;
        @NotEmpty(message = "location should not be empty")
        private String location;
        private Double latitude;
        private Double longitude;
        private Long categoryId;
        private String keyword;
        @NotNull(message = "allowedSize should not be empty")
        private int allowedSize;

        //单独处理
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        private Timestamp startTime;
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        private Timestamp endTime;
        private String detail;
        private String picture;
        private MultipartFile pictureFile;
        private List<String> imageUrls;
        private String richDescription;
    }

