package com.xnelo.filearch.common.json;

import io.quarkus.arc.Arc;
import org.jboss.logging.Logger;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

public class JsonUtil {
  private static final Logger LOG = Logger.getLogger(JsonUtil.class);
  private static ObjectMapper objectMapper;

  public static ObjectMapper getMapper() {
    if (objectMapper == null) {
      objectMapper = Arc.container().instance(ObjectMapper.class).get();
    }
    return objectMapper;
  }

  public static String toJsonString(Object toConvert) {
    try {
      return getMapper().writeValueAsString(toConvert);
    } catch (JacksonException e) {
      LOG.errorf(
          e, "Error converting object(%s) to JSON.", toConvert.getClass().getCanonicalName());
      return toConvert.toString();
    }
  }

  public static <T> T toObject(String jsonString, Class<T> toClass) {
    try {
      return getMapper().readValue(jsonString, toClass);
    } catch (Exception e) {
      LOG.errorf(e, "Error converting JSON(%s) to Object(%s)", jsonString, toClass.getName());
      return null;
    }
  }
}
