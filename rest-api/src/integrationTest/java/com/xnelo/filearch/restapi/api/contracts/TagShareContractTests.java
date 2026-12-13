package com.xnelo.filearch.restapi.api.contracts;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

@QuarkusTest
class TagShareContractTests {
  @Inject ObjectMapper objectMapper;

  @Nested
  class DeserializationTests {
    @Test
    void testTagShareContractDeserialization() {
      String json =
          """
              {
                "tag_id": 44,
                "group_id": 7
              }
              """;

      TagShareContract deserialized = objectMapper.readValue(json, TagShareContract.class);

      assertEquals(44, deserialized.getTagId());
      assertEquals(7L, deserialized.getGroupId());
    }
  }
}
