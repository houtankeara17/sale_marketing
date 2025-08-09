package edu.keara.sale_maketing.api.salesGroup.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record SalesGroupUpdateDto(
        @NotNull
        UUID salesGroupId,
        @NotBlank
        String salesGroupTitle,
        @NotNull
        LocalDateTime activeAt,
        LocalDateTime expireAt,
        @NotNull
        Integer enableStatus
) {
}
