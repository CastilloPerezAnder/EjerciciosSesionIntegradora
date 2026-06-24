/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciosesionintegradora;

/**
 *
 * @author LAB-USR-LNORTE
 */
public class Almacenamiento {
    
    private Grupo[] listaGrupos;
    private int nroGrupos;

    public Almacenamiento(int nroGrupos) {
        this.nroGrupos = nroGrupos;
        listaGrupos = new Grupo[nroGrupos];
    }

    public void imprimirReporte(Grupo[] listaGrupos) {
        

        System.out.println("===== REPORTE DE GRUPOS =====");

        for (int i = 0; i < listaGrupos.length; i++) {
            System.out.println("Grupo " + (i + 1));
            System.out.println(listaGrupos[i]);
            System.out.println();
        }
    }
}
