/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio4;


public class Familia {
    private final Persona juan;
    private final Persona alberto;
    private final Persona ana;
    private final Persona mama;
    
    public Familia(int edadJuan) {
        
        this.juan = new Persona("Juan", edadJuan);
        
        int edadAlberto = (2 * edadJuan) / 3;
        int edadAna = (4 * edadJuan) / 3;
        
        this.alberto = new Persona("Alberto", edadAlberto);
        this.ana = new Persona("Ana", edadAna);
        
        int edadMama = edadJuan + edadAlberto + edadAna;
        this.mama = new Persona("Mama", edadMama);
    }
    
    public void mostrarEdades() {
        System.out.println(juan);
        System.out.println(alberto);
        System.out.println(ana);
        System.out.println(mama);
    }
}
