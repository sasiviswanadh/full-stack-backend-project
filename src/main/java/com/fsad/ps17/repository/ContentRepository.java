package com.fsad.ps17.repository;

import com.fsad.ps17.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentRepository extends JpaRepository<Content, Long> {
}
