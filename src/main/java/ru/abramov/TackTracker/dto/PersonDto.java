package ru.abramov.TackTracker.dto;


import jakarta.validation.constraints.NotNull;
import ru.abramov.TackTracker.util.PasswordMatches;

@PasswordMatches
public class PersonDto {

    @NotNull
    private String username;
    @NotNull
    private String password;

    @NotNull(message = "Подтверждение пароля не может быть пустым")
    private String passwordConfirm;




    public PersonDto(String username, String password, String passwordConfirm) {
        this.username = username;
        this.password = password;
        this.passwordConfirm = passwordConfirm;
    }

    public PersonDto() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPasswordConfirm() {
        return passwordConfirm;
    }

    public void setPasswordConfirm(String passwordConfirm) {
        this.passwordConfirm = passwordConfirm;
    }
}
