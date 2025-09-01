public class Main{
    public static void main(String[] args){

        int[] numbers = new int[]{2, 3, 2, 1, 4, 12, 4, 2, 132};

        int maxValue=numbers[0];

        //se obtiene el valor maximo
        for(int i=1; i<numbers.length; i++){
            if(maxValue<numbers[i]){
                maxValue = numbers[i];
            }
        }

        int[] repetition = new int[maxValue+1];
        int[] orderedNumbers = new int[numbers.length];

        //el array de repeticion se llena diciendo cuantos numeros se repiten en el array
        for(int i=0; i<numbers.length; i++){
            repetition[numbers[i]]++;
        }

        //llenamos el array con los incrementos secuenciales
        for(int i=1; i<repetition.length; i++){
            repetition[i]=repetition[i]+repetition[i-1];       
        }
    
        //formando el array ordenado
        for (int i = 0; i < numbers.length; i++) {
            orderedNumbers[--repetition[numbers[i]]] = numbers[i];
        }
    
        //Este algoritmo sirve para numeros positivos, en caso de querer hacer apra negativos tambien
        //vamos a calcular la diferencia del minValue con el MaxValue, por ejemplo -3 - 3, la diferencia es 6, entonces vamos a crear un
        //array de repeticion del 0 al 6 donde idx 0 es -3 y idx 3 es 0 y finalmente idx 6 es 3, literalmente se recorren
        //impresion de numeros ordenados
        for(int i=0; i<orderedNumbers.length; i++){
            System.out.println(orderedNumbers[i]);
        }

    }
}