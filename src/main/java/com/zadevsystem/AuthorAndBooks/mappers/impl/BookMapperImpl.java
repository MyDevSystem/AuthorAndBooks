package com.zadevsystem.AuthorAndBooks.mappers.impl;

import com.zadevsystem.AuthorAndBooks.domain.dto.BookDto;
import com.zadevsystem.AuthorAndBooks.domain.entities.BookEntity;
import com.zadevsystem.AuthorAndBooks.mappers.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class BookMapperImpl implements Mapper<BookEntity, BookDto> {

    private ModelMapper modelMapper;

    public BookMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public BookDto mapTo(BookEntity bookEntity) {
        return modelMapper.map(bookEntity, BookDto.class);
    }

    @Override
    public BookEntity mapFrom(BookDto bookDto) {
        return modelMapper.map(bookDto, BookEntity.class);
    }
}
