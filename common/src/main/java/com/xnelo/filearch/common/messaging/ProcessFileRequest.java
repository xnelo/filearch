package com.xnelo.filearch.common.messaging;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record ProcessFileRequest(
    long fileId,
    long ownerId,
    long folderId,
    String storageKey,
    String originalFilename,
    String mimeType) {}
