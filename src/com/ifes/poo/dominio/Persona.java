package com.ifes.poo.dominio;

public class Persona {

    private String nombre;
    private int edad;
    public Celular celular;
    private Dni dni;
    private CuentaBancaria[] cuentas;
    private int cantidadCuentas = 0;

    public Persona(String nombre, int edad, Dni dni) {
        this.nombre = nombre;
        this.edad = edad;
        this.dni = dni;

    }

    public Persona(String nombre, int maxCuentas) {
        this.nombre = nombre;
        this.cuentas = new CuentaBancaria[maxCuentas];
    }

      public boolean esMayorDeEdad() {
        return edad >= 18;
    }


    public void agregarCuentas(CuentaBancaria cuenta) {

        if (cantidadCuentas < cuentas.length) {
            cuentas[cantidadCuentas] = cuenta;
            cantidadCuentas++;
        }
    }

    public void mostrarCuentas() {
        System.out.println("Cuentas de " + nombre + ":");
        for (int i = 0; i < cantidadCuentas; i++) {
            System.out.println("Saldo: $" + cuentas[i].getSaldo());
        }
    }

    public Celular getCelulare() {
        return celular;
    }

    public void setCelular(Celular celular) {
        this.celular = celular;
    }

    public Dni getDni() {
        return dni;
    }

    public void setDni(Dni dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

}
