package com.example.myvpn.Models;

public class Server {
    private String ServerCountry;
    private String FlagUrl;
    private String Ovpn;
    private String OvpnUsername;
    private String OvpnPassword;

    public Server() {
    }

    public Server(String serverCountry, String ovpn, String flagUrl, String ovpnUsername, String ovpnPassword) {
        ServerCountry = serverCountry;
        Ovpn = ovpn;
        FlagUrl = flagUrl;
        OvpnUsername = ovpnUsername;
        OvpnPassword = ovpnPassword;
    }

    public String getServerCountry() {
        return ServerCountry;
    }

    public void setServerCountry(String serverCountry) {
        ServerCountry = serverCountry;
    }

    public String getOvpnUsername() {
        return OvpnUsername;
    }

    public void setOvpnUsername(String ovpnUsername) {
        OvpnUsername = ovpnUsername;
    }

    public String getOvpnPassword() {
        return OvpnPassword;
    }

    public void setOvpnPassword(String ovpnPassword) {
        OvpnPassword = ovpnPassword;
    }

    public String getOvpn() {
        return Ovpn;
    }

    public void setOvpn(String ovpn) {
        Ovpn = ovpn;
    }

    public String getFlagUrl() {
        return FlagUrl;
    }

    public void setFlagUrl(String flagUrl) {
        FlagUrl = flagUrl;
    }
}
