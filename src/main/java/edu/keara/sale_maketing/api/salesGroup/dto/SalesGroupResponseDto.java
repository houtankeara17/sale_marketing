package edu.keara.sale_maketing.api.salesGroup.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record SalesGroupResponseDto(
        UUID salesGroupId,
        String salesGroupCode,
        String salesGroupTitle,
        LocalDateTime activeAt,
        LocalDateTime expireAt,
        Integer operationStatus,
        Integer enableStatus) {
}
