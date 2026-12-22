package model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UserCredentials {

    String email;
    String password;
}