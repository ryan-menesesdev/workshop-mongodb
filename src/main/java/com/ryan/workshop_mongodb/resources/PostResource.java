package com.ryan.workshop_mongodb.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ryan.workshop_mongodb.domain.Post;
import com.ryan.workshop_mongodb.resources.util.URL;
import com.ryan.workshop_mongodb.service.PostService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/posts")
public class PostResource {
    private PostService postService;

    public PostResource(PostService postService) {
        this.postService = postService;
    }

    @GetMapping()
    public ResponseEntity<List<Post>> findAll() {
        return ResponseEntity.ok().body(postService.findAll());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Post> findById(@PathVariable String id) {
        return ResponseEntity.ok().body(postService.findById(id));
    }

    @GetMapping(value = "/titlesearch")
    public ResponseEntity<List<Post>> findByTitle(@RequestParam(value="text", defaultValue="") String text) {
        String encodedText = URL.decodeParam(text);
        return ResponseEntity.ok().body(postService.findByTitle(encodedText));
    }

    @GetMapping(value = "/fullsearch")
    public ResponseEntity<List<Post>> fullsearch(
        @RequestParam(value="text", defaultValue="") String text, 
        @RequestParam(value="minDate") String minDate, 
        @RequestParam(value="maxDate") String maxDate
        ) {

        String encodedText = URL.decodeParam(text);
        LocalDate encodedMinDate = URL.convertDate(minDate);
        LocalDate encodedMaxDate = URL.convertDate(maxDate);
        return ResponseEntity.ok().body(postService.fullSearch(encodedText, encodedMinDate, encodedMaxDate));
    }
}
