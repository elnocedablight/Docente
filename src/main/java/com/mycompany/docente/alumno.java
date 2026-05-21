/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.docente;

/**
 *
 * @author ysg754774
 */
public class alumno implements socializan, evalua{
    
    @Override
    public void socializar (){
        System.out.println("el alunmo socializa con sus compañeros y maestros");
    }
    
    @Override
    public void evaluar(){
        System.out.println("el alunmo evalua al maestro");
    }
}
