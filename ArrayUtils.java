
/**
 * Clase ArrayUtils: contiene implementaciones de rutinas fundamentales
 * sobre arreglos.
 * 
 * @author N. Aguirre
 * @version 0.1
 */
public class ArrayUtils
{
    
    /**
     * Comprueba si un elemento (entero) pertenece a un arreglo.
     */
    public boolean pertenece(int elem, int[] arreglo) {
        if (arreglo == null)
            throw new IllegalArgumentException("Arreglo nulo");
        for(Integer numeros: arreglo){
         if(numeros == elem){
          return true; 
       }
      }
      return false;
    }
    
    /**
     * Calcula la suma de los elementos de un arreglo de enteros
     */
    public int suma(int[] arreglo) {
      int total = 0;
      for(Integer numero: arreglo){
       total += numero;  
      }
      return total;
    }
    
    /**
     * Calcula el valor mínimo de un arreglo de reales
     */
    public float minimo(float[] arreglo) {
      assert arreglo != null;
      float minimo = arreglo[0];
      
      for(int i = 0;i<arreglo.length;i++){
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
      assert arreglo != null;
      float maximo = arreglo[0];
      for(int i = 0;i<arreglo.length;i++){
      if(maximo<arreglo[i]){
        maximo = arreglo[i];
        }  
        }
      return maximo;
    }
    
    
    /**
     * Calcula el valor promedio de un arreglo de reales
     */
    public float promedio(float[] arreglo) {
      float resultado = 0; 
      int i = arreglo.length;
     for(float numero:arreglo){
        resultado += numero;
        }
     return resultado/i;  
    }
    
    /**
     * Retorna un arreglo con los primeros n números de Fibonacci
     */
    public int[] fibSequence(int n) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
       if (n <= 0) return new int[0];
       if (n == 1) return new int[]{0};
        
       int[] arreglo= new int[n];
       arreglo[0] = 0;
       arreglo[1] = 1;
       for(int i = 2;i<n;i++){
         arreglo[i]= arreglo[i-1] + arreglo[i-2];
        }

       return arreglo;
    }
    
    /**
     * Calcula la mediana de un arreglo de reales
     */
    public float mediana(float[] arreglo) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        float guardado = 0;
        for(int i = 0;i<arreglo.length;i++){
          for(int j = i+1;j<arreglo.length;j++){
           if(arreglo[i]>arreglo[j]){
             guardado = arreglo[i];
             arreglo[i]=arreglo[j];
             arreglo[j]=guardado;
            } 
            }
        }
        

        return arreglo[arreglo.length/2];
    }
    
    /**
     * Comprueba si dos arreglos de enteros son iguales
     */
    public boolean iguales(int[] arr1, int[] arr2) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        if(arr1.length != arr2.length){
        return false;
        }
        
        for(int i = 0;i<arr1.length;i++){
          if(arr1[i] != arr2[i]){
            return false;
            }
        }
        
        return true;
    }
    
    /**
     * Comprueba si un arreglo tiene valores repetidos
     */
    public boolean tieneRepetidos(int[] arreglo) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        for(int i = 0;i<arreglo.length;i++){
          for(int j=i+1;j<arreglo.length;j++){
            if(arreglo[i] == arreglo[j]){
            return true;
            }
            
            }
         
        }
        return false;
    }
    
    /**
     * Comprueba si un arreglo tiene dos valores cuya suma dé cero.
     */
    public boolean tieneOpuestos(float[] arreglo) {
        //TODO: Completar la implementación, reemplazando la línea siguiente
        float suma = 0;
        for(int i = 0;i<arreglo.length;i++){
          for(int j=i+1;j<arreglo.length;j++){
            suma = arreglo[i] + arreglo[j];  
            if(suma == 0){
            return true;
            }
            
        }
       }
        return false;
    }
}
