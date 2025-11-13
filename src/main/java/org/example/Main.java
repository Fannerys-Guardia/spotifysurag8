package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        //spotify
        //Necesitamos registrar Ncanciones en la base de datos
        //de Spotify, cada cancion debe tener

        //id
        //Nombre
        //artista
        //duracion
        //genero
        //año de lanzamieto
        //clasificacion edad

       //Ncesidades (Intentar no pasarme de 50 lineas de codigo)

        Scanner pedirDato = new Scanner(System.in);
        ArrayList<HashMap<String, Object>>canciones = new ArrayList<>();
        HashMap<String,Object>cancion=new HashMap<>();
        while (true){

            System.out.print("Digita el nombre de la cancion: ");
            cancion.put("nombre",pedirDato.nextLine());

            System.out.print("Digita el artista de la cancion: ");
            cancion.put("artista", pedirDato.nextLine());

            System.out.print("Digita el genero de la cancion: ");
            cancion.put("genero",pedirDato.nextLine());

            System.out.print("Digita el año delanzamiento: ");
            cancion.put("añoLanzamiento",pedirDato.nextLine());

            System.out.print("Digita la clasificación: ");
            cancion.put("Clasificacion",pedirDato.nextLine());

            System.out.print("Digita el id de lacancion: ");
            cancion.put("id", pedirDato.nextInt());

            System.out.print("Digita la duracion de la cancion en minutos: ");
            cancion.put("Duracion",pedirDato.nextDouble());

            pedirDato.nextLine();


        }



    }
}