//Joao Lucas de Lima Souza

import java.util.Scanner;

class CalcBasica {
    
    public static void main(String args[]){ 
      Scanner teclado = new Scanner(System.in);

        System.out.println("----------------------------------------------------");
        System.out.println("-         CALCULADORA (CTRL + C PARA SAIR)         -");
        System.out.println("-             João Lucas de Lima Souza             -");
        System.out.println("----------------------------------------------------");
      
        Runtime.getRuntime().addShutdownHook(new Thread(){
            public void run() {
                System.out.println("\n\n\nSistema encerrado.\n\n\n");
            }
        });
        while(true) { 
        System.out.print("Digite o primeiro valor a ser calculado: ");
        String operando1 = teclado.nextLine();
        System.out.print("Digite o operador: ");
        String operador = teclado.nextLine();
        System.out.print("Digite o segundo valor a ser calculado: ");
        String operando2 = teclado.nextLine();
        
        try{
        double num1 = Double.parseDouble(operando1);
        double num2 = Double.parseDouble(operando2);
        double result = 0;

        switch (operador) {
            case "+":
                result = num1 + num2;
                    break;
            case "-":
                result = num1 - num2;
                    break;
            case "x":
                result = num1 * num2;
                    break;
            case "/":
                result = num1 / num2;
                    break;
            default:
                System.out.println("Operador Invalido!");
                continue;
      }
        System.out.printf("Resultado = %.2f\n", result);
        }catch (Exception e){
        System.out.println("Valor invalido!\n");
        }   
    }

}
}
