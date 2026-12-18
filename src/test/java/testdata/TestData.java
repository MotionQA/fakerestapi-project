package testdata;

import models.User;

public class TestData {
    public static final User DEFAULT_USER = User.builder()
            .id(0)
            .userName("String")
            .password("String")
            .build();

    public static final User INVALID_USER = User.builder().build();
}
