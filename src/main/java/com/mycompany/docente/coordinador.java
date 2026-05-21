/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.docente;

/**
 *
 * @author ysg754774
 */
public class coordinador implements socializan, Coordina{
    
    @Override
    public void socializar(){
        System.out.println("El coordinador socializa con alunmos y docentes");
    }
    
    @Override
    public void coordinar(){
        System.out.println("el coordinador lleva el control");
    }


    
    
    
    
}
