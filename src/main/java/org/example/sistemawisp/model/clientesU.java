package org.example.sistemawisp.model;

import java.sql.Date;

public class clientesU {
    int id;
    String nombre;
    String direccion;
    String telefono;
    int paquete;
    Date pago;
    String antena;
    String email;
    String ip;
    String lastNameMa;
    String lastNamePa;
    String mac;
    String router;

    public clientesU(int id, String nombre, String direccion, String telefono, int paquete, Date pago, String antena, String email, String ip, String lastNameMa, String lastNamePa, String mac, String router) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.paquete = paquete;
        this.pago = pago;
        this.antena = antena;
        this.email = email;
        this.ip = ip;
        this.lastNameMa = lastNameMa;
        this.lastNamePa = lastNamePa;
        this.mac = mac;
        this.router = router;
    }

    public String getAntena() {
        return antena;
    }

    public void setAntena(String antena) {
        this.antena = antena;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getLastNameMa() {
        return lastNameMa;
    }

    public void setLastNameMa(String lastNameMa) {
        this.lastNameMa = lastNameMa;
    }

    public String getLastNamePa() {
        return lastNamePa;
    }

    public void setLastNamePa(String lastNamePa) {
        this.lastNamePa = lastNamePa;
    }

    public String getMac() {
        return mac;
    }

    public void setMac(String mac) {
        this.mac = mac;
    }

    public String getRouter() {
        return router;
    }

    public void setRouter(String router) {
        this.router = router;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getPaquete() {
        return paquete;
    }

    public void setPaquete(int paquete) {
        this.paquete = paquete;
    }

    public Date getPago() {
        return pago;
    }

    public void setPago(Date pago) {
        this.pago = pago;
    }
}
