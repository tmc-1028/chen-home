package com.chen.demo;


public class JD implements Switch {
    private String name;
    private boolean status;

    public JD(String name, boolean status) {
        this.name = name;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public boolean isStatus() {
        return status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    @Override
    public void press() {
        status = !status;
    }

}
