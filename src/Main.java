//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//           ### 1. **Par ou Ímpar**
//           Peça ao usuário que digite um número inteiro e diga se ele é par ou ímpar.
//           Usa: `if` e operador `%`.
//        System.out.println("Digite um numero:");
//        int num = sc.nextInt();
//        if(num % 2 == 0){
//            System.out.println("O numero e par");
//        }
//        else{
//            System.out.println("O numero e impar");
//        }

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Digite um numero:");
//        int num = sc.nextInt();
//        String mensage = (num % 2 == 0) ?" O numero e Par" : "O numero e Impar";
//        System.out.println(mensage);

//                ### 2. **Senha simples**
//                Peça ao usuário uma senha. Se for igual a "1234",
//                exiba "Acesso concedido", senão, "Acesso negado".

//                 Scanner sc = new Scanner(System.in);
//                  System.out.println("Digite uma senha:");
//                  int senha = sc.nextInt();
//                  //IF(){}
//                 if(senha == 1234){
//                 System.out.println("Acesso concedido!");
//                 }
//                 else {
//                     System.out.println("Acesso negado!");
//                 }
//        ### 3. **Número dentro de intervalo**
//         Pergunte um número e diga se ele está entre 10 e 20 (inclusive).
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Digite um numero:");
//        int numero = sc.nextInt();
//        // if(){}
//        if (numero >= 10 && numero <=20){
//            System.out.println("Esta Entre 10 e 20");
//        }
//        else {
//            System.out.println("Nao esta Entre 10 e 20");
//        }

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Digite dois numeros:");
//        int numero1 = sc.nextInt();
//        int numero2 = sc.nextInt();
//        if(numero1 == numero2){
//            System.out.println("Numeros iguais");
//        }
//        else if (numero1 > numero2){
//            System.out.println("numero1 maior");
//        }
//        else {
//            System.out.println("numero2 maior");
//        }

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Digite uma nota de 0 a 10:");
//        int nota = sc.nextInt();
//
//        if(nota>= 9){
//            System.out.println("A");
//        } else if (nota >=7) {
//            System.out.println("B");
//
//        }
//        else if (nota >=5){
//            System.out.println("C");
//        }
//        else {
//
//            System.out.println("D");
//        }

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Digite o ano");
//        int ano = sc.nextInt();
//        if(ano % 400 == 0  || ano % 4 == 0){
//            System.out.println("O ano e bissesto");
//        }
//        else{
//            System.out.println("O ano nao e bissesto");
//        }

//        int numero = 1;
//        while(numero<=10){
//            System.out.println(numero);
//            numero++;
//        }
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Digite a senha");
//        int senha1 = sc.nextInt();
//        int senha2 = 123;
//        int tentativas =2;
//        while(senha2!=senha1&&tentativas>0){
//            System.out.println("Senha errada");
//            System.out.println("Digite a senha novamente");
//            senha1 = sc.nextInt();
//            tentativas--;
//
//
//
//        }
//        if (senha2==senha1) {
//            System.out.println("Acertou");
//        }
//        else {
//            System.out.println("Nao Acertou");
//        }
//        **2 - Contador Crescente**
//        Crie um programa que use um laço while para imprimir os números de 1 a 10 no console.
//        int numero = 10 ;
//
//        while(numero >=1){
//            System.out.println(numero);
//            numero --;
//        }
//        **1 - Repetição de Processo**
//        Escreva um programa que imprime a mensagem "Executando o processo..."
//        e, em seguida, pergunta ao usuário se ele deseja executar o processo novamente.
//        Se o usuário digitar 's' (ou 'S'), o processo se repete. Caso contrário, o programa é encerrado.
//        O do-while é ideal aqui, pois o processo sempre executa pelo menos uma vez.

        //Scanner sc = new Scanner(System.in);
        //System.out.println("Digite um numero inteiro");
        //int soma = sc.nextInt();

//factorial
        int n = 5;
        int factorial = 1;
        for (int i = 1; i <=n; i++) {
            factorial *= i;
            System.out.println(factorial);
        }










    }
}