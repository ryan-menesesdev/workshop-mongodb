package com.ryan.workshop_mongodb.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ryan.workshop_mongodb.domain.Post;
import com.ryan.workshop_mongodb.repository.PostRepository;

@Service
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public Post findById(String id) {
        return postRepository.findById(id).orElse(null);
    }

    public List<Post> findByTitle(String text) {
        return postRepository.searchByTitle(text);
    }

    public List<Post> fullSearch(String text, LocalDate minDate, LocalDate maxDate) {
        maxDate.plusDays(1);
        return postRepository.fullSearch(text, minDate, maxDate);
    }
}
