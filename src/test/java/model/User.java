package model;

import com.github.javafaker.Faker;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class User {

    private static final Faker USER = new Faker();

    private final String email;
    private final String password;
    private final String name;

    public static User newUser() {
        return User.builder()
                .email("student_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12) + "@yandex.ru")
                .password(USER.regexify("[A-Za-z0-9]{12}"))
                .name(USER.name().firstName().replace(" ", ""))
                .build();
    }
}