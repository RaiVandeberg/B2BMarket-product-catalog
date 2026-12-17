package com.e_commerce.b2bmarket.product.catalog.application.product.query;

import com.e_commerce.b2bmarket.product.catalog.application.PageModel;

import java.util.UUID;

public interface ProductQueryService {
    ProductDetailOutput findById(UUID productId);
    PageModel<ProductDetailOutput> filter(Integer size, Integer number);
}
