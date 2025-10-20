/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;
import java.lang.Math.*;
import java.util.Scanner;

/**
 *
 * @author ALEJO
 */
public class Ejercicio1 {
static Scanner sc = new Scanner (System.in);

/*
                    FUNCIONES
*/
 
    public static void main(String[] args) {
        /*
        
        EJERCICIOS EN CLASE
        
        */
        int num1 = 0, num2=0, opcion=0, cont=0;
        double peso=0,altura=0;
        System.out.println("""
                           Calculadora básica
                           
                           Ingrese 0 para ir al programa ó 1 para salir del programa
                          
                           """);
        cont = sc.nextInt();
        while (cont == 0){
            System.out.println("""
                           Calculadora básica
                           
                            Ingrese:
                            1. Sumar
                            2.Restar
                            3. Multiplicar
                            4. Dividir
                            5. Calcular IMC
                            0. Salir del programa
                           """);
        opcion = sc.nextInt();
        
            if (opcion <=4) {
                System.out.println("ingrese el primer numero");
         num1 = sc.nextInt();
            System.out.println("ingrese el segundo numero");
        num2 = sc.nextInt();
         
            }
             
            
        switch (opcion) {
            case 1:
                System.out.println("La suma es : " + sumar(num1,num2));
                break;
            case 2 :
                System.out.println("La resta es: " + restar(num1,num2));
                break;
            case 3:
                System.out.println("La multiplicacion es: " + multiplicar(num1,num2));
                break;
            case 4:
                if (num2  !=0) {
                    System.out.println("La division es: " + division(num1,num2));
                }
                
                else{
                    System.out.println("El dividendo no puede ser 0");
                }
                break;
                case 5:
                    System.out.println("ingrese el peso");
                    peso  = sc.nextDouble();
                    System.out.println("ingrese la altura en metros");
                    altura  = sc.nextDouble();
                    altura = altura*100;
                System.out.println("El IMC dado es: " + imc(peso,altura));
                break;
             default :
                System.out.println("No e valido");
                break;
                 
        }
        System.out.println("ingrese  1 para salir del programa o 0 para seguir");
        cont  =  sc.nextInt();
            if (cont == 1) {
                System.out.println("adiós");
            }
        }
        
        
        
    }
    public static double imc (double peso,double  altura){

            double resultado = peso + Math.pow(altura,2);
            return resultado;
        }
    
    public static int sumar (int num1,int num2){
            int resultado = num1 + num2;
            return resultado;
        }
    public static int restar (int num1,int num2){
            int resultado = num1 - num2;
            return resultado;
        }
    public static int multiplicar(int num1,int num2){
            int resultado = num1 * num2;
            return resultado;
        }
    public static int division (int num1,int num2){
            int resultado = num1 + num2;
            return resultado;
            
        }
    /*
    
    EJERCICIOS DE TAREA ANÁLISIS Y DISEÑO
    
    */
    public static void ejercicio1 (int num1){
            
            double cuadrado = Math.pow(num1,2);
            double cubo = Math.pow(num1,3);
 
           System.out.println("El cuadrado es: " + cuadrado);
           System.out.println("El cubo es: " + cubo);
        } // EJERCICIO 1
    
    public static void ejercicio2 (int radio){
            double area = Math.PI * Math.pow(radio, (double) 2);
            double perimetro = 2 * Math.PI * radio;
            System.out.println("El area del circulo es: " + area);
            System.out.println("El perimetro del circulo es: " + perimetro);
        } // EJERCICIO 2
    
    public static void ejercicio3 (double divisor,double dividendo){
            System.out.println("Ingrese el dividendo");
            dividendo = sc.nextDouble();
            System.out.println("Ingrese el divisor");
            divisor = sc.nextDouble();
            double cociente = dividendo / divisor;
            double residuo = cociente * divisor - dividendo;
            System.out.println("el valor del residuo es: " + residuo);  
        } // EJERCICIO 3
    
    public static void ejercicio4 (double apotema,double lado){
            System.out.println("Ingrese el apotema de la figura");
            apotema = sc.nextDouble();
            System.out.println("Ahora, ingrese el lado de la figura");
            lado = sc.nextDouble();
            double perimetro = lado * 5;
            double area = perimetro * apotema / 2; 
            System.out.println("el valor del area es: " + area + " y el perimetro es: " + perimetro);
        } // EJERCICIO 4
    
    public static void ejercicio5 (double media, double suma){
        double[] notas = new double[5];
            for (int i = 0; i < notas.length; i++) {
                System.out.println("Ingrese la nota del estudiante");
                notas[i] = sc.nextDouble();
                suma += notas[i];
            }
            media = suma/ notas.length;
           System.out.println("La media de las notas es: " + media);
        } // EJERCICIO 5
    
    public static void ejercicio6 (int num1,int num2){
            int resultado = num1 + num2;
            System.out.println("La suma es: " + resultado);
            
        }   // EJERCICIO 6
    
    public static void ejercicio7 (double cuadrado){
            double numero = 243;
            cuadrado = Math.pow(numero,2);
            System.out.println("El cuadrado del numero: " + numero + " es: " + cuadrado);
        }   // EJERCICIO 7
    
    public static void ejercicio8 (double altura, double base, double area, double perimetro){
            System.out.println("digite la base del rectángulo");
            base = sc.nextDouble();
            System.out.println("digite la altura del rectángulo");
            altura = sc.nextDouble();
            area = base * altura;
            perimetro = base * 2 + altura * 2;
            System.out.println("el perimetro del rectángulo es: " + perimetro + "  y el area es: " + area);

        }   // EJERCICIO 8
    
    public static void ejercicio9 (double radio, double area,double altura, double volumen){
            System.out.println("Ingrese el radio del cilindro:");
            radio = sc.nextDouble();
            System.out.println("Ingrese la altura del cilindro:");
            altura = sc.nextDouble();
            area = 2 * Math.PI * radio * (radio + altura);
            volumen = Math.PI * Math.pow(radio, 2) * altura;
            System.out.println("El área del cilindro es: " + area);
            System.out.println("El volumen del cilindro es: " + volumen);

        }   // EJERCICIO 9
    
    public static void ejercicio10 (String marca, String modelo, String salida){
            System.out.println("Ingrese la marca del auto:");
            marca = sc.nextLine();
            System.out.println("Ingrese el modelo del auto:");
            modelo = sc.nextLine();
            salida = modelo + " " + marca;
            System.out.println("La marca y modelo del carro es: " + salida);
    }   // EJERCICIO 10

    public static void ejercicio11 (double cateto1,double cateto2,double hipotenusa){
            System.out.println("Ingrese el cateto n°1:");
        cateto1 = sc.nextDouble();
        System.out.println("Ingrese el cateto  n°2:");
        cateto2 = sc.nextDouble();

        hipotenusa = Math.sqrt(Math.pow(cateto1,2)+ Math.pow(cateto2,2));

        System.out.println("La hipotenusa del triángulo es: " + hipotenusa);

        }   // EJERCICIO 11
    
    public static void ejercicio12 (double semiper, double area){
            double[] lados = new double[3];
            for (int i = 0; i < lados.length; i++) {
            System.out.println("digite los tres lados del triángulo");
            lados[i] = sc.nextDouble();
            semiper += lados[i];
            semiper /= 2;
            }
 
            area = Math.sqrt(semiper * (semiper - lados[0]) * (semiper - lados[1]) * (semiper - lados[2]));
            System.out.println("el area del rectángulo es: " + area);

        }   // EJERCICIO 12
    
    public static void ejercicio13 (double numero, double cuadrado){
            System.out.println("digite el número para calcular su cuadrado");
            numero = sc.nextInt();
            cuadrado = Math.pow(numero,2);
            System.out.println("el cuadrado del numero " + numero + " es: " + cuadrado);

        }   // EJERCICIO 13
    
    public static void ejercicio14 (double radio, double theta, double x, double y){
            System.out.println("digite el radio de la coordenada polar ");
            radio = sc.nextDouble();
            System.out.println("digite el valor de theta de la coordenada polar");
            theta = sc.nextDouble();
            theta = theta * Math.PI / 180;
            System.out.println("el valor de theta de grados a radianes es: " + theta);
            x = radio * Math.cos(theta);
            y = radio * Math.sin(theta);
            System.out.println("las coordenadas dadas convertidas al plano cartesiano son X = " + x + " , e Y = " + y);

        }   // EJERCICIO 14
    
    public static void ejercicio15 (int num1,int num2, int cambio){
            System.out.println("los numeros ingresados son: " + num1 + " y " + num2);
            cambio = num1;
            num1 = num2;
            num2 = cambio;
            System.out.println("el resultado del primer numero es: " + num1 + ", y el segundo es:" + num2);
   

        }   // EJERCICIO 15
    
    public static void ejercicio16 (double pies,double pulgadas, double yardas){
            System.out.println("digite el valor de pies de medida ");
            pies = sc.nextDouble();
            pulgadas = pies * 12;
            yardas = pulgadas / 36;
            System.out.println("de pies a pulgadas son = " + pulgadas + " y de pulgadas a yardas es: " + yardas);

        }   // EJERCICIO 16
    
    public static void ejercicio17 (double km, double millamarina, double millas){
             System.out.println("digite el valor de los kilómetros");
            km = sc.nextDouble();
            km = km * 1000;
            millamarina = km / 1852;
            millas = km / 1609;
            System.out.println("de kilómetros a millas son = " + millas + " y de kilómetros a millas marinas son = " + millamarina);

        }   // EJERCICIO 17
    
    public static void ejercicio18 (double cm,double pulgadas){
            System.out.println("digite el valor de los centímetros ");
            cm = sc.nextDouble();
            pulgadas = cm / 2.54;
            System.out.println("de centímetros a pulgadas son = " + pulgadas);

        }   // EJERCICIO 18
    
    public static void ejercicio19 (double costo,double pago, double cambio){
            System.out.println("digite el costo del articulo");
            costo = sc.nextDouble();
            System.out.println("digite el cambio entregado");
            pago = sc.nextDouble();
            cambio = pago - costo;
            System.out.println("el cambio a entregar es: " + cambio);

        }   // EJERCICIO 19
    
}

    
    

