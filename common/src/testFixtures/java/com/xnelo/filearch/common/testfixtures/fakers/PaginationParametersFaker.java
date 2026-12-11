package com.xnelo.filearch.common.testfixtures.fakers;

import com.xnelo.filearch.common.model.PaginationParameters;
import com.xnelo.filearch.common.model.SortDirection;
import net.datafaker.Faker;

public class PaginationParametersFaker {

  private static final Faker faker = new Faker();

  public static PaginationParameters generateInstance() {
    return new PaginationParameters(
        faker.random().nextLong(100),
        faker.random().nextInt(100),
        faker.selection().oneOf(SortDirection.class));
  }
}
