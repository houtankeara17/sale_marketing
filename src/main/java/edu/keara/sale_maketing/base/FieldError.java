package edu.keara.sale_maketing.base;

import lombok.Builder;

@Builder
public record FieldError(String field, String message) {
}
