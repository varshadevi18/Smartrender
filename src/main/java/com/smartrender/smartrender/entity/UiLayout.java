package com.smartrender.smartrender.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "layouts")
public class UiLayout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "user_type")
    private String userType;

    @Column(name = "device_type")
    private String deviceType;

    @Column(name = "layout_content")
    private String layoutContent;

    // getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }
    public String getDeviceType() { return deviceType; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }
    public String getLayoutContent() { return layoutContent; }
    public void setLayoutContent(String layoutContent) { this.layoutContent = layoutContent; }
}
