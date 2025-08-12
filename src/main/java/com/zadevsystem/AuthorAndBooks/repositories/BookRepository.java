package com.zadevsystem.AuthorAndBooks.repositories;

import com.zadevsystem.AuthorAndBooks.domain.entities.BookEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends CrudRepository<BookEntity, String> {
}