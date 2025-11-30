package com.autobots.automanager.util;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class PageUtils {

    public static <T> Page<T> createPage(List<T> content, Pageable pageable, long totalElements) {
        return new PageImpl<>(content, pageable, totalElements);
    }
}