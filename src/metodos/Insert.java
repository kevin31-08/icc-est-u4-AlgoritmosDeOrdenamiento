package metodos;

public class Insert {
    public static Resultados ordenar(int[] arreglo,boolean asc) {

        System.out.println("==== METODO INSERCION ==== \n");
        int comparaciones=0;
        int cambios=0;
        int iteraciones=0;
        int i;
        int j;
        int movimiento= 1;

        for ( i = 1; i < arreglo.length; i++) {
            iteraciones++;

            j =i;
            int aux = arreglo[i];
            boolean cambio = false;
            System.out.print("I" + movimiento + "   ");
            
            while (j > 0 ) {
                comparaciones++;
                if (!orden(arreglo[j - 1], aux, asc)) {
                    break;
                }

                arreglo[j]=arreglo[j-1];
                j--;
                cambio=true; 
                cambios++;
            }
            arreglo[j] = aux;
            for(int numeros : arreglo){
                System.out.print(numeros + " ");
            }
            int numeros;
            if(j> 0){
                numeros = j - 1;

            }else{
                numeros =-1;

            }
            String cambionumero;
            if(cambio){
                cambionumero= "si";

            }else cambionumero = "no";
            System.out.print("  a= "+ numeros);

            if (numeros != -1) {
                System.out.print("  [a]= " + arreglo[numeros]);

                
            }else{
                System.out.print("  [a]=-");

            }
            System.out.print("  b= " + j);
            System.out.print("  [b]= " + arreglo[j]);

            System.out.println("   cambio= " + cambionumero);

            movimiento++;
        }
        System.out.println("\n === Arreglo Ordenado === ");
        imprimir(arreglo);
        return new Resultados(comparaciones, cambios, iteraciones);

    }

    public static void imprimir(int[] arreglo) {
        for (int n : arreglo) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
    public static boolean orden(int a,int b, boolean asc){
        if (asc) {
            return a> b; //ascendente
        }else{
            return a< b; // descendente
        }
    }
}