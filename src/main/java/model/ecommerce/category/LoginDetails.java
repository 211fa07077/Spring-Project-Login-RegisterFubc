package model.ecommerce.category;

public class LoginDetails {
    private String name;
    private Integer password;

    public LoginDetails() {
    }

    public LoginDetails(String name, Integer password) {
        this.name = name;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPassword() {
        return password;
    }

    public void setPassword(Integer password) {
        this.password = password;
    }
}
