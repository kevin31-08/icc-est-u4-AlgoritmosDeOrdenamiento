package metodos;

public class Resultados {
    int comparaciones;
    int cambios;
    int iteraciones;

    public Resultados (int comparaciones,int cambios,int iteraciones){
        this.comparaciones= comparaciones;
        this.cambios=cambios;
        this.iteraciones=iteraciones;

    }

    @Override
    public String toString() {
        return  "                                     comparaciones:" + comparaciones + 
                "\n                                     cambios:" + cambios + 
                "\n                                     iteraciones:" + iteraciones;
                
    }
    

}