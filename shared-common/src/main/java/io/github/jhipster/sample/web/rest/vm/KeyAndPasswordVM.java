package io.github.jhipster.sample.web.rest.vm;

/**
 * View Model object for storing the user's key and password.
 */
public class KeyAndPasswordVM {

    private String key;

    private String newPassword;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        Objects.requireNonNull(key, "key cannot be null");
        this.key = key;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        Objects.requireNonNull(newPassword, "newPassword cannot be null");
        this.newPassword = newPassword;
    }
}
