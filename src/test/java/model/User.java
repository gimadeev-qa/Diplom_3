package model;

import com.github.javafaker.Faker;

import java.util.UUID;

public class User {

    private static final Faker USER = new Faker();

    private final String email;
    private final String password;
    private final String name;

    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getName() { return name; }

    public static User newUser() {
        return new User(
                "student_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12) + "@yandex.ru",
                USER.regexify("[A-Za-z0-9]{12}"),
                USER.name().firstName().replace(" ", "")
        );
    }
}