/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.docente;

/**
 *
 * @author ysg754774
 */
public class Principal {

    public static void main(String[] args) {

        Docente d = new Docente();

        d.socializar();
        d.evaluar();

        System.out.println("----------------");

        alumno a = new alumno();

        a.socializar();
        a.evaluar();

        System.out.println("----------------");

        coordinador c = new coordinador();

        c.socializar();
        c.coordinar();

    }

}
