import java.util.Scanner;

public class MayorSalario {

    public static void main(String[] args) {
        
         Scanner sc = new Scanner(System.in);
         double [] salario = new double[2];//Arreglo para almacenar 2 valores
         
         for (int i=0;i<2;i++){ //solicitar 2 veces los salarios
          System.out.println("Ingrese salario " + (i+1) + ":"); //Capturar salarios de empleados
           salario[i] = sc.nextDouble(); //guardar salarios
                     
         }
         sc.close(); //Cierro scanner
         
         double salarioMayor = salario [0]; //definir primer salario como mayor para comparar
         
         //determinar salario mayor
         for (int i=1;i<2;i++){
         if (salario[i] > salarioMayor) {
             salarioMayor = salario[i];
         }
      
         }
         System.out.println("El salario mayor es:" + salarioMayor);
         
    }
    
}
