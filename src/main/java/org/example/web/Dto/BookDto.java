package org.example.web.Dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Данные книги")
public record BookDto(
        @Schema(description = "Уникальный идентификатор книги", example = "123e4567-e89b-12d3-a456-426614174000")
        String id,

        @Schema(description = "Название книги", example = "Clean Architecture")
        String title,

        @Schema(description = "Автор книги", example = "Robert C. Martin")
        String author,

        @Schema(description = "Цена", example = "45.00")
        double price
) {}
