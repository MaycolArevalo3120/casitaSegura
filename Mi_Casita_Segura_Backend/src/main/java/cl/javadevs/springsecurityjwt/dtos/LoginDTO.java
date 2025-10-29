package cl.javadevs.springsecurityjwt.dtos;

import lombok.Data;

@Data
public class LoginDTO {
    private String username;
    private String password;
    private String email;
}
