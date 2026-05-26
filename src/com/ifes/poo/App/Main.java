
package com.ifes.poo.App;

import com.ifes.poo.dominio.Auto;
import com.ifes.poo.dominio.Celular;
import com.ifes.poo.dominio.CuentaBancaria;
import com.ifes.poo.dominio.Dni;
import com.ifes.poo.dominio.Persona;

public class Main {
  public static void main(String[] args) {

    // instanciamos la clase Celular
    Celular celularAlumno = new Celular();
    Celular celularProfesor = new Celular();

    // accedemos con getter setter
    celularAlumno.setBateria(20);
    celularProfesor.setBateria(50);
    celularAlumno.setMarca("Motorola");
    celularProfesor.setMarca("Samsung");
    celularAlumno.setModelo("G15");
    celularProfesor.setModelo("A31");

    // Usamos los metodos de negocio
    celularAlumno.mostrarEstado();
    celularAlumno.cargar(50);
    celularAlumno.estadoBateria();
    celularAlumno.usar(80);

    // metodos constructores instanciamos con parametros
    Celular celularConParametros = new Celular("Apple", "Iphone", 45);
    celularConParametros.mostrarEstado();

    // Variables de clase se declaran en la clase "public static int contador";
    // pertenecen a la clase no a los objetos
    int cantidadDeCelularesInstanciados = Celular.getContador();
    System.out.println("Se instanciaron: " + cantidadDeCelularesInstanciados + " Celulares");

    // Arreglos primitivos guardan valores
    int[] notas = new int[3];
    notas[0] = 8;
    notas[1] = 6;
    notas[2] = 9;

    for (int i = 0; i < notas.length; i++) {
      System.out.println("indice: " + i + " Numero " + notas[i]);
    }

    // arreglos de objetos guardan referencias
    Persona[] personas = new Persona[3];
    personas[0] = new Persona("Juan", 30,new Dni("23546565"));
    personas[1] = new Persona("Ana", 17,new Dni("253645756"));
    personas[2] = new Persona("Luis", 40, new Dni ("2647575886"));
     // Recorrer y mostrar nombres
        for (int i = 0; i < personas.length; i++) {
            System.out.println("Nombre: " + personas[i].getNombre());

            if (personas[i].esMayorDeEdad()) {
                System.out.println(" -> Es mayor de edad");
            } else {
                System.out.println(" -> Es menor de edad");
            }
        }


    // recorrer arreglo con for each
    System.out.println("Recorrer arreglo con for each");
    for (Persona p : personas) {
      System.out.println(p.getNombre());
    }

    

    Auto auto = new Auto(); // Composición : se instancia el objeto motor en el costructor de auto
    auto.getMotor().setPotencia(30);

    //Dni dni = new Dni("345466557");
    //Persona (1) ──── (1) DNI
    Persona persona = new Persona("Juan", 49, new Dni("254637465"));
    //System.out.println(persona.getDni().getNumero());

    //Persona (1) ──── (0..*) CuentaBancaria
    Persona persona2 = new Persona("Jose", 2);
    CuentaBancaria cuenta1 = new CuentaBancaria(50000);
    persona2.agregarCuentas(cuenta1);
    persona2.mostrarCuentas();

    

  }

}
