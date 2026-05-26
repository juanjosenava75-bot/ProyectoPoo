package com.ifes.poo.dominio;

public class Celular {

    // atributos

    private String marca;
     String modelo;
    protected  int bateria;
     public boolean encendido;
     
     
     public static int contador;

    // metodos
    public Celular (String marca , String modelo , int bateria){
       //hace referencia al atributo del objeto
        this.marca = marca;
        this.bateria= bateria;
        this.modelo= modelo;
        contador++;

    }
    public Celular (){
        //this() llama a otro constructor de la misma clase 
        this("Sin marca", "Sin modelo",0);
    }

    public String getMarca() {
        return marca;
    }
     public void setMarca(String marca) {
         this.marca = marca;
     }
     public String getModelo() {
         return modelo;
     }
     public void setModelo(String modelo) {
         this.modelo = modelo;
     }
     public boolean isEncendido() {
         return encendido;
     }
     public void setEncendido(boolean encendido) {
         this.encendido = encendido;
     }
    public int getBateria (){
        return bateria;
    }
    public void setBateria(int bateria){
        if(bateria >= 0 && bateria <= 100 ){
            this.bateria = bateria;
        }
    }

    public static int getContador(){
        return contador;
    }

    public void mostrarEstado() {

        String estado = encendido ? "Encendido" : "Apagado";

        System.out.println("Marca: " + marca + " " + "Modelo: " + modelo + " " + estado);

    }

    public void cargar(int cantidad) {
        if (bateria >= 100) {
            System.out.println("El celular ya está lleno.");
        } else {
            int faltante = 100 - bateria;
            int cargaRealizada;

            if (cantidad > faltante) {
                cargaRealizada = faltante;
            } else {
                cargaRealizada = cantidad;
            }

            bateria += cargaRealizada;
            System.out.println("Se cargó " + cargaRealizada + "%, batería actual: " + bateria + "%");
        }
    }

    public void usar(int cantidad) {
        if (bateria <= 0) {

            System.out.println("El celular esta apagado sin bateria " + bateria + " %");

        } else {
            int cargaUsada = 0;

            if (bateria > cantidad) {
                cargaUsada = cantidad;
            } else {
                cargaUsada = bateria;
            }
            bateria -= cargaUsada;
            System.out.println("nivel actual : " + bateria + " se uso : " + cargaUsada);

        }

    }

    public void estadoBateria() {
        String estado = "";
        if (bateria == 0) {
            estado = "El celular está apagado";
        } else if (bateria <= 20) {
            estado = "Batería baja";
        } else if (bateria <= 80) {
            estado = "Batería en nivel ";
        } else {
            estado = "Batería llena";
        }
        System.out.println(estado);
    }

}
