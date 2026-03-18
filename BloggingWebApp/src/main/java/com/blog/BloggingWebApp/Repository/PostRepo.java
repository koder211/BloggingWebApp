package com.blog.BloggingWebApp.Repository;

import com.blog.BloggingWebApp.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo extends JpaRepository<Post,Integer> {
}
