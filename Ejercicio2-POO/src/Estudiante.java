import java.util.Scanner;

public class Estudiante {
    private String nombre;
    private String paralelo;
    //usamos string y no entero porque hay cedulas que inician con 0
    private String cedula  ;
    private int edad;
    //Mate,naturales,sociales,quimica
    private float[] notas= new float[4];


    public void ingresardatos(){

        Scanner teclado=new Scanner(System.in);

        System.out.println("Ingrese el nombre: ");
        nombre= teclado.nextLine();
        System.out.println("Ingrese el paralelo: ");
        paralelo= teclado.nextLine();
        System.out.println("Ingrese el cedula: ");
        cedula= teclado.nextLine();
        System.out.println("Ingrese el edad: ");
        edad= teclado.nextInt();
        ingresarnotas();

    }

    public void ingresarnotas(){
        Scanner teclado=new Scanner(System.in);

        for (int i=0; i<notas.length; i++){
            System.out.println("Ingrese la nota de la materia: "+(i+1));
            notas[i]=teclado.nextFloat();


        }
    }

    public void mostraradtos(){
        System.out.println("Nombre: "+nombre);
        System.out.println("Paralelo: "+paralelo);
        System.out.println("Cedula: "+cedula);
        System.out.println("Edad: "+edad);
        for(int i=0;i<notas.length;i++){
            System.out.println("Materias "+(i+1)+" notas " +notas [i]);

        }
        System.out.println("Promedio: "+promedio ());
    }

    public float promedio(){
        float acum=0;
            for(int i=0; i<notas.length; i++ ){
                acum=acum+notas[i];
            }
            return acum/notas.length;
    }
}
