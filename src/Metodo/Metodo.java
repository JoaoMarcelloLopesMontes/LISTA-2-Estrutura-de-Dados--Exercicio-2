/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Metodo;

public class Metodo {
    public Metodo(){
    super();
    
    }
    
    public int Divisao(int Divisor,int Dividendo){
    if(Divisor < Dividendo) return Divisor;
            return Divisao(Divisor - Dividendo,Dividendo);
          
    
    
    }
}
