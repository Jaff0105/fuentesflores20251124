/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fuentesflores20251124;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic 
        
       GrafoRecursivo grafo = new GrafoRecursivo(4);
       
       grafo.insertarNodo('A'); //indice 0
       grafo.insertarNodo('B'); //indice 1
       grafo.insertarNodo('C'); //indice 2
       grafo.insertarNodo('D'); //indice 3
        
       
       grafo.conectar(0, 1); //arista(A,B)
       grafo.conectar(0, 2);
       grafo.conectar(1, 3);
       grafo.conectar(2, 3);
        
       System.out.println("Recorrido Depth First Search (DFS) desde el nodo A");
       
       grafo.dfs(0);
       //teoricamente el recorrido es
       //visita nodo A
       //luego visita nodo B
       //luego visita D
       //luego retrocede (vuelve a la raiz) y visita C
       
    }
    
}
