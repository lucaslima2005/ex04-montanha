//Nome: Lucas Lima Silva de Paula
//Matrícula: 1261937681

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);

        int N;

        System.out.println("Digite o valor de N: ");
        N = leia.nextInt();

        if(N <= 0){
            System.out.println("Valor inválido, N deve ser maior que zero!");
        } else{

        while(N<=5){
            System.out.printf("%d\n",N);
            N++;
        }
    }
    }
}
