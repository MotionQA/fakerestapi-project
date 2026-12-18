package testdata;

import models.User;

public class TestData {
    public static final User DEFAULT_USER = User.builder()
            .id(0)
            .userName("String")
            .password("String")
            .build();

    public static final User NULL_USER = User.builder()
            .id(0)
            .userName(null)
            .password(null)
            .build();

    public static final String INVALID_ID_TYPE_JSON = """
            {
              "id": "invalid_id",
              "userName": "String",
              "password": "String"
            }
            """;

}
