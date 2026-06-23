
/**
 * Clase NumberUtils: contiene implementaciones de rutinas fundamentales
 * sobre números.
 * 
 * @author N. Aguirre
 * @version 0.1
 */
import java.util.ArrayList;
import java.util.Collections;

public class NumberUtils
{
    ArrayUtils calculadora = new ArrayUtils();
    /**
     * Comprueba si un número es primo.
     */
    public boolean esPrimo(int n) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        int i = 0;
        boolean esPrimo = false;
        while(i<n && !esPrimo){
        if(i==0 || i==1 ){
        i = i+1;
        }else if(n % i == 0){
        return false;
        }
         i++;}
        return true;
    }
    
    /**
     * Comprueba si un número es compuesto.
     */
    public boolean esCompuesto(int n) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        int i = 0;
        boolean esCompuesto = false;
        while(i<n && !esCompuesto){
        if(i==0 || i==1 ){
        i = i+1;
        }else if(n % i == 0){
        return true;
        }
         i++;}
        return false;
    }

    /**
     * Calcula el máximo común divisor de dos números.
     */
    public int maximoComunDivisor(int n, int m) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        int mcd=0;
         if(n<m){
            while(m != 0){ 
             mcd = n % m;
             n = m;
             m = mcd;
            }
        }else if(m<n){
            while(n != 0){ 
             mcd = m % n;
             m = n;
             n = mcd;
            }
            return m;
        }
         
         
        return n;
    }
    
    public int minimoComunDivisor(int n , int m ){
        boolean encontrado = false;
        int i = 2;
        while(!encontrado){
        if(n%i==0 && m%i==0){
            encontrado=true;
        
        }
        i++;
        }
        return i;
    }
    
    
    /**
     * Calcula el mínimo común múltiplo de dos números.
     */
    public int minimoComunMultiplo(int n, int m) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        boolean encontrado = false;
        int multiploM = m;
        int multiploN = n;
        int i = 0;
        while(multiploN != multiploM){    
        if(multiploM>multiploN){
         multiploN = multiploN + n;   
        }else{
         multiploM = multiploM + m;
        
        }
        }
        return multiploM;
    }
    
    /**
     * Calcula los divisores de un número.
     */
    public ArrayList<Integer> divisores(int n) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        ArrayList<Integer> div = new ArrayList<Integer>();
        for(int i = 1;i<n;i++){
        if(n % i == 0){
        div.add(i);
        }
        
        }
        return div;
    }
    
    /**
     * Calcula los primeros n números primos
     */
    public int[] primos(int n) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        int[] primos = new int[n];
        int j = 0;
        for(int i = 1;i<primos.length;i++){
        if(esPrimo(i)){
        primos[j] = i;
        j = j + 1;
        }
        
        }
        return primos;
    }
    
    /**
     * Calcula el n-ésimo número de Fibonacci
     */
    public int nthFib(int n) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
    int[] arreglo = calculadora.fibSequence(n + 1);
    return arreglo[n];
    }
    
    /**
     * Calcula los dígitos de un número entero positivo.
     */
    public ArrayList<Integer> digitos(int n) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        ArrayList<Integer> digitos = new ArrayList<Integer>();
        int digito = 0;
        while(n>0){
        digito = n % 10;
        digitos.add(digito);
        n = n/10;
        }
        Collections.reverse(digitos);
        return digitos;
    }
    
    /**
     * Calcula el valor mínimo de un arreglo de reales
     */
    public float minimo(float[] arreglo) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        float minimo = arreglo[0];
        for(int i=0;i<arreglo.length;i++){
        if(arreglo[i]<minimo){
        minimo = arreglo[i];
        }
        
        }
        return minimo;
    }
    
    /**
     * Calcula el valor máximo de un arreglo de reales
     */
    public float maximo(float[] arreglo) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        float maximo = arreglo[0];
        for(int i = 0;i<arreglo.length;i++){
        if(arreglo[i]>maximo){
        maximo=arreglo[i];
        }
        }
        return maximo;
    }
    
    
    /**
     * Calcula el valor promedio de un arreglo de reales
     */
    public float promedio(float[] arreglo) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        int i = arreglo.length;
        float total = 0;
        for(float numero:arreglo){
        total = total + numero;
        }
        
        return total/i;
    }
    
    /**
     * Retorna un arreglo con los primeros n números de Fibonacci
     */
    public int[] fibSequence(int n) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        return null;
    }
    
    /**
     * Calcula la mediana de un arreglo de reales
     */
    public float mediana(float[] arreglo) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        return 0;
    }
    
    /**
     * Comprueba si dos arreglos de enteros son iguales
     */
    public boolean iguales(int[] arr1, int[] arr2) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        return false;
    }
    
    /**
     * Comprueba si un arreglo tiene valores repetidos
     */
    public boolean tieneRepetidos(int[] arreglo) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        return false;
    }
    
    /**
     * Comprueba si un arreglo tiene dos valores cuya suma dé cero.
     */
    public boolean tieneOpuestos(float[] arreglo) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        return false;
    }
    
}
