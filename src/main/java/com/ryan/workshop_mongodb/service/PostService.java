package com.ryan.workshop_mongodb.service;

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
}
