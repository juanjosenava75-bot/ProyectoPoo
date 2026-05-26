package com.ifes.poo.dominio;

public class Auto {
    private String marca;
    private String modelo;
    private int velocidad;
    private Motor motor ;

    // Constructor por defecto
    public Auto() {
        this.marca = "Desconocida";
        this.modelo = "Genérico";
        this.velocidad = 0;
        this.motor = new Motor();
        
        
    }

    // Constructor con parámetros
    public Auto(String marca, String modelo, int velocidadInicial) {
        this.marca = marca;
        this.modelo = modelo;
        if (velocidadInicial < 0) {
            this.velocidad = 0;
        } else {
            this.velocidad = velocidadInicial;
        }
    }

    // Getters y Setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getVelocidad() { return velocidad; }
    public void setVelocidad(int velocidad) {
        if (velocidad < 0) {
            this.velocidad = 0;
        } else {
            this.velocidad = velocidad;
        }
    }

    // Métodos de negocio
    public void acelerar(int cantidad) {
        velocidad += cantidad;
        System.out.println("El auto aceleró " + cantidad + " km/h. Velocidad actual: " + velocidad);
    }

    public void frenar(int cantidad) {
        if (cantidad > velocidad) {
            velocidad = 0;
        } else {
            velocidad -= cantidad;
        }
        System.out.println("El auto frenó " + cantidad + " km/h. Velocidad actual: " + velocidad);
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }
}

