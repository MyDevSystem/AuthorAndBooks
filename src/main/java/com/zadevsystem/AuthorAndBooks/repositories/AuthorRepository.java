package com.zadevsystem.AuthorAndBooks.repositories;

import com.zadevsystem.AuthorAndBooks.domain.entities.AuthorEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends CrudRepository<AuthorEntity, Long> {

}
