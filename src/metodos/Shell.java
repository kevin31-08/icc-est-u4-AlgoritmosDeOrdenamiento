package metodos;

public class Shell {
     public static  Resultados ordenar(int[] arreglo,boolean asc) {
        System.out.println("==== Metodo Shell ====");
        int comparaciones = 0;
        int cambios= 0;
        int iteraciones= 0;
        int i ;
        int j ;
        int gap = arreglo.length / 2;
        int movimiento = 1;
         
        while (gap > 0) {
            
        
            for (i = gap; i < arreglo.length; i++) {
                iteraciones++;
                j = i ;
                int aux = arreglo[i];
                boolean cambio= false;
                
                System.out.print("I" + movimiento + "  ");
                while (j >= gap)  {
                    comparaciones ++;
                    if (!orden(arreglo[j - gap],aux,asc) ){
                        break;
                    }
                    arreglo[j]= arreglo[j-gap];
                    j -= gap;
                    cambio=true;
                    cambios++;
                }
                arreglo[j]= aux;
                cambios++;
                
                for (int n : arreglo) {
                    System.out.print(n + " ");

                }
                int numeros;
                if (j>= gap) {
                    numeros = j - gap;
                    
                }else{
                    numeros= -1;
                }
                String cambionumero;
                
                if (cambio) {
                    cambionumero ="si";
                }else{
                    cambionumero="no";
                }
                
                System.out.print("  Gap: "+ gap  );
                System.out.print("  a= "+ numeros  );
                if (numeros !=-1) {
                    System.out.print("  [a]="+ arreglo[numeros]);
                }else{
                    System.out.print("  [a]=-");
                }
                System.out.print("  b="+ j);
                System.out.print("  [b]="+ arreglo[j]);
                System.err.println("   cambio= "+ cambionumero);

                movimiento++;
             }   
             gap /= 2;    
       } 
       System.out.println("\n Arreglo Ordenado");     
       imprimir(arreglo); 

       return new Resultados(comparaciones,
         cambios, 
         iteraciones)  ;
    }

    public static void imprimir (int arreglo[]) {
        for (int numeros  : arreglo){

            System.out.print(numeros + " "); 

        }
        System.out.println();
        
        
        
     }
     public static boolean orden(int numeros, int b , boolean asc) {
        if (asc) {
            return numeros<b; //ascendente
        }else{
            return numeros> b; // descendente
        }

        
     }

}