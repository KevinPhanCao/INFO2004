    package com.example.backend.controller.model;

    import java.time.LocalDateTime;

    import javax.validation.constraints.NotEmpty;

    import org.springframework.format.annotation.DateTimeFormat;

    import com.fasterxml.jackson.annotation.JsonFormat;

    import lombok.Data;

<<<<<<< HEAD
@Data
public class EventRequestVO {
    @NotEmpty(message = "name should not be empty")
    private String name;
    @NotEmpty(message = "description should not be empty")
    private String description;
    @NotEmpty(message = "location should not be empty")
    private String location;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    private String keyword;
    private Long categoryId;
}
=======
    @Data
    public class EventRequestVO {
        @NotEmpty(message = "name should not be empty")
        private String name;
        @NotEmpty(message = "description should not be empty")
        private String description;
        @NotEmpty(message = "location should not be empty")
        private String location;
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        private LocalDateTime startTime;
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        private LocalDateTime endTime;
        private String keyword;
        private Double latitude;
        private Double longitude;
    }
>>>>>>> 632dc91734a9b0fa3ddcd79e8b969063f16eea91
