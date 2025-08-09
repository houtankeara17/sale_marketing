package edu.keara.sale_maketing.api.salesGroup.dto;

import lombok.Builder;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Builder
public record SalesGroupFilterDto(
        String search,
        List<String> salesGroupCodes,
        String salesGroupTitle,
        List<UUID> excludeSalesGroupIds,
        Integer activeStatus,
        Integer enableStatus,
        List<String> requestFields,
        List<Map<String, String>> sorting
) {
}
