/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.docente;

/**
 *
 * @author ysg754774
 */
public class Docente implements socializan,evalua {
    
    @Override
    public void evaluar (){
        System.out.println ("el docente evalua al estudiante");
       
    }
    @Override
    public void socializar(){
        System.out.println("el docente socializa con los alunmos y el coordinador");
    }

}
