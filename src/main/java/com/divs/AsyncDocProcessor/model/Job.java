package com.divs.AsyncDocProcessor.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {
    @Id
    private String id;
    @Indexed
    private String status;
    private String filePath;
    private String result;
    private int attempts;
    private int priority;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}