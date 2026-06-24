/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciosesionintegradora;

/**
 *
 * @author LAB-USR-LNORTE
 */
public class Ejecucion {
    public static void main(String[] args) {

        Pais p1 = new Pais("Brasil", 5, 22);
        Pais p2 = new Pais("Argentina", 3, 18);
        Pais p3 = new Pais("Francia", 2, 16);
        Pais p4 = new Pais("España", 1, 16);

        Grupo grupo1 = new Grupo(p1, p2, p3, p4);

        Grupo[] grupos = new Grupo[1];
        grupos[0] = grupo1;

        Almacenamiento almacenamiento = new Almacenamiento(1);
        almacenamiento.imprimirReporte(grupos);
    }
}