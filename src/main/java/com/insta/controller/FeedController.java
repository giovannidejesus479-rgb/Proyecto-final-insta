package com.insta.controller;

import com.insta.model.ResultadoPublicacion;
import com.insta.service.FeedService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/feed")
public class FeedController {

    private final FeedService feedService;

    public FeedController(FeedService feedService) {
        this.feedService = feedService;
    }

    @GetMapping
    public ResponseEntity<List<ResultadoPublicacion>> obtenerFeed() {
        return ResponseEntity.ok(feedService.obtenerFeed());
    }

    @GetMapping("/ranking")
    public ResponseEntity<List<ResultadoPublicacion>> obtenerRanking() {
        return ResponseEntity.ok(feedService.obtenerRanking());
    }

    @GetMapping("/virales")
    public ResponseEntity<List<ResultadoPublicacion>> obtenerVirales() {
        return ResponseEntity.ok(feedService.obtenerVirales());
    }
}
