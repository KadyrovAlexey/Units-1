package com.example.demo.service.PostService;
import com.example.demo.model.Post.Post;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {
    public List<Post> listAllPosts()
    {
        List<Post> list = new ArrayList<>();
        Post post1 = new Post("bgsxktnkbdvgsra vhlmbhkjdjskvndjkn", 65);
        list.add(post1);
        Post post2 = new Post("caxstvghj", 6);
        list.add(post2);
        Post post3 = new Post("uyoegubhkgibgjhbgjmmhgbkjbhjhkgjkb", 5);
        list.add(post3);
        return list;
    }
}
