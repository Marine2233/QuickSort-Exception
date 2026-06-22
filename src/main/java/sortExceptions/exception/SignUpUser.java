package sortExceptions.exception;

public class SignUpUser {
    private String login;
    private String password;

    public SignUpUser(String login, String password)throws IllegalArgumentException {
        this.login = login;
        if (password.length() <= 8)throw new
                IllegalArgumentException("Пароль должен содержать более 8 символов.");
        this.password = password;
    }
}
