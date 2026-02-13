package com.devstack.pos.module;

public class  loginData {
    private int statusCode;
    private boolean Status;
    private String msg;
    private String email;
    private String displayName;

    public loginData() {
    }

    public loginData(int statusCode, boolean status, String msg, String email, String displayName) {
        this.statusCode = statusCode;
        Status = status;
        this.msg = msg;
        this.email = email;
        this.displayName = displayName;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public boolean isStatus() {
        return Status;
    }

    public void setStatus(boolean status) {
        Status = status;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }
}
