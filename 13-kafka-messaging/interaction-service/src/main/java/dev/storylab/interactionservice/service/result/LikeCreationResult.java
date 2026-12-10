package dev.storylab.interactionservice.service.result;

import dev.storylab.interactionservice.dto.LikeResponse;

public record LikeCreationResult(
        LikeResponse response,
        boolean created
) {
}
