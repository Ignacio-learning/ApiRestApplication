package com.desafioAlura.ApiRest.controller;


import com.desafioAlura.ApiRest.domain.topic.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topics")
public class TopicController {
    @Autowired
    private TopicRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity register(@RequestBody @Valid TopicRegistrationData data) {
        if (repository.existsByTitleAndMessage(data.title(), data.message())) {
            return ResponseEntity.badRequest().body("Duplicate topic found.");
        }
        var topic = repository.save(new Topic(data));
        return ResponseEntity.ok(new TopicDetailData(topic));
    }

    @GetMapping
    public ResponseEntity<Page<TopicDetailData>> list(@PageableDefault(size = 10, sort = "createdAt") Pageable pagination) {
        return ResponseEntity.ok(repository.findAll(pagination).map(TopicDetailData::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity detail(@PathVariable Long id) {
        var topic = repository.getReferenceById(id);
        return ResponseEntity.ok(new TopicDetailData(topic));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity update(@PathVariable Long id, @RequestBody @Valid TopicUpdateData data) {
        var optionalTopic = repository.findById(id);
        if (optionalTopic.isPresent()) {
            var topic = optionalTopic.get();
            topic.updateData(data); // Asegúrate de que Topic.java tenga este método [cite: 10, 57]
            return ResponseEntity.ok(new TopicDetailData(topic));
        }
        return ResponseEntity.notFound().build();
    }
}
