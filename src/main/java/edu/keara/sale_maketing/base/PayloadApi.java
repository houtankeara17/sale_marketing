package edu.keara.sale_maketing.base;

import lombok.Builder;

@Builder
// PayloadApi<T> means that the class can hold any type T as its payload.
public record PayloadApi<T>(Boolean success,
        Integer code,
        String message,
        String error,
        T payload) {
}