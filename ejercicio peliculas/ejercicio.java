import java.util.Scanner;

class ejercicio{
    public static void main(String[]args){
        Scanner entrada = new Scanner(System.in);


        String[] pelicula = new String [10];
        pelicula[0] = "dumbo";
        pelicula[1] = "toy story";
        pelicula[2] = "la monja";
        pelicula[3] = "rambo";
        pelicula[4] = "wanted";
        pelicula[5] = "totoro";
        pelicula[6] = "avatar";
        pelicula[7] = "fredyy";
        pelicula[8] = "cara cortada";
        pelicula[9] = "cars 2";




        int [][] datos;
        int carnet;
        int cantidad;
        int puntuacion;

       System.out.println("identifique con su no. de carnet");
       carnet = entrada.nextInt();

           System.out.println("¿cuantas personas calificara las peliculas?");
           cantidad = entrada.nextInt();

           datos= new int [cantidad][10];

           for (int i = 0; i < cantidad; i++){
                System.out.println("persona" + (i +1));
                for(int j = 0; j < 10; j++){
                        System.out.println("ingrese la puntucaicon para la pelicula:" + pelicula[j]);
                        puntuacion = entrada.nextInt();

                        datos[i][j] = puntuacion;
                }
           }
    }
}