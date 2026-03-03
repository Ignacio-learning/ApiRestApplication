package com.desafioAlura.ApiRest.domain.topic;

import java.time.LocalDateTime;

public record TopicDetailData(
        Long id,
        String title,
        String message,
        LocalDateTime createdAt,
        TopicStatus status,
        String author,
        String course
) {
    // Este constructor es vital para que las líneas 29, 34 y 40 funcionen [cite: 8, 9]
    public TopicDetailData(Topic topic) {
        this(topic.getId(), topic.getTitle(), topic.getMessage(),
                topic.getCreatedAt(), topic.getStatus(),
                topic.getAuthor(), topic.getCourse());
    }
}