/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.clase2009;

import java.util.Scanner;

/**
 *
 * @author juanh
 */
public class ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int [][] A=new int [3][4];
        int [][] B=new int [3][4];
        int [][] C=new int [3][4];
        Scanner lector=new Scanner (System.in);
        int i,j;
        System.out.println("Ingrese los valores de la matriz A");
        //Ciclo para las filas
        for (i=0;i<3;i++){
            //Ciclo para las columnas
            for (j=0;j<4;j++){
                A[1][j]=lector.nextInt();
            }
        }
        
        System.out.println("Ingrese los valores de la matriz B");
        //Ciclo para las filas
        for (i=0;i<3;i++){
            //Ciclo para las columnas
            for (j=0;j<4;j++){
                B[i][j]=lector.nextInt();
            }
        }
        
        for (i=0;i<3;i++){
            //Ciclo para las columnas
            for (j=0;j<4;j++){
                C[i][j]=A[i][j]+B[i][j];
                System.out.println("|"+C[i][j]+"|");
            }
            System.out.println("");
        }    
    }
    
}
