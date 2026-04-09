package com.activosfijos.activosFijos.util;

import com.activosfijos.activosFijos.Dto.PageResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

public class PageMapper {

    public static <T, D>PageResponseDto<D> toPageDto (Page<T> page, Function<T, D> mapper){

        List<D> content = page.getContent()
                .stream()
                .map(mapper)
                .toList();

        return PageResponseDto.<D>builder()
                .content(content)
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .last(page.isLast())
                .first(page.isFirst())
                .build();

    }
}
