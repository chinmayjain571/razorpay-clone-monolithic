package com.project.razorpay.merchant.mapper;

import com.project.razorpay.merchant.cache.ApiKeyCacheEntry;
import com.project.razorpay.merchant.dto.response.ApiKeyResponse;
import com.project.razorpay.merchant.entity.ApiKey;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ApiKeyMapper {
    List<ApiKeyResponse> toResponseList(List<ApiKey> apiKeyList);

    @Mapping(target = "merchantId", source = "merchant.id")
    ApiKeyCacheEntry toCacheEntry(ApiKey apiKey);
}
