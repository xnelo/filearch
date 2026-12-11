package com.xnelo.filearch.common.testfixtures.fakers;

import com.xnelo.filearch.common.usertoken.UserToken;
import com.xnelo.filearch.common.usertoken.UserTokenImpl;
import java.util.UUID;
import net.datafaker.Faker;

public class UserTokenFaker {
  private static final Faker faker = new Faker();

  public static UserToken generateInstance() {
    return UserTokenImpl.builder()
        .id(UUID.randomUUID().toString())
        .firstName(faker.name().firstName())
        .lastName(faker.name().lastName())
        .username(faker.credentials().username())
        .email(faker.internet().emailAddress())
        .build();
  }
}
