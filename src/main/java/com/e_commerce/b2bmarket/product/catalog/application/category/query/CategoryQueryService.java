package com.e_commerce.b2bmarket.product.catalog.application.category.query;

import com.e_commerce.b2bmarket.product.catalog.application.PageModel;

import java.util.UUID;

public interface CategoryQueryService {
    PageModel<CategoryDetailOutput> filter(Integer size, Integer number);
    CategoryDetailOutput findById(UUID categoryId);
}
