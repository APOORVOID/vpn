package com.example.myvpn.Models;

public class ServerInfo {
    private String flagUrl;
    private String country;
    private int ipport;
    private String ipAddress;
    private int ping;

    public ServerInfo() {
    }

    public ServerInfo(int ping, String ipAddress, int ipport, String country, String flagUrl) {
        this.ping = ping;
        this.ipAddress = ipAddress;
        this.ipport = ipport;
        this.country = country;
        this.flagUrl = flagUrl;
    }

    public String getFlagUrl() {
        return flagUrl;
    }

    public void setFlagUrl(String flagUrl) {
        this.flagUrl = flagUrl;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getIpport() {
        return ipport;
    }

    public void setIpport(int ipport) {
        this.ipport = ipport;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public int getPing() {
        return ping;
    }

    public void setPing(int ping) {
        this.ping = ping;
    }
}

