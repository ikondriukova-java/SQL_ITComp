package com.solvd.itcompany.models;

public class Profile {

    private Long id;
    private Long userId;
    private String phone;

    public Profile() {}

    public Profile(Long id, Long userId, String phone) {
        this.id = id;
        this.userId = userId;
        this.phone = phone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return "Profile{id=" + id + ", userId=" + userId + ", phone='" + phone + "'}";
    }
}
