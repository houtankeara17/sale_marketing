package edu.keara.sale_maketing.api.salesGroup.dto;

import java.util.List;
import java.util.UUID;

public record SalesGroupSnippetFilterDto(
        String search,
        List<String> salesGroupCodes,
        String salesGroupTitle,
        List<UUID> excludeSalesGroupIds
) {
}
