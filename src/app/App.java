package app;

import entity.Calcular;
import entity.Conta;
import entity.ContaEmpresa;
import entity.ContaPoupanca;

public class App {
    public static void main(String[] args) throws Exception {
        
        Conta conta = new Conta(1010, "Breno", 0.0);
        ContaEmpresa contaEmpresa = new ContaEmpresa(
                1011,
                "BRE",
                0.0,
                500.0
        );

        // UPCASTING
        Conta c1 = contaEmpresa;
        Conta c2 = new ContaEmpresa(
                1012, 
                "SRA", 
                0.0, 
                300.0);
        Conta c3 = new ContaEmpresa(
                1013, 
                "Roberto", 
                0.0, 
                0.01);
    
        // DOWNCASTING
        // ContaEmpresa ce1 = conta;
        // ContaEmpresa ce2 = (ContaEmpresa) conta;
        // ContaEmpresa ce3 = (ContaEmpresa) c3;

        ContaEmpresa ce4 = (ContaEmpresa) c2;

        if (c2 instanceof ContaEmpresa){
            ContaEmpresa c4 = (ContaEmpresa) c2;
            System.out.println("Sou uma conta empresa!");
        }
        
        if (c2 instanceof ContaPoupanca){
            ContaPoupanca c4 = (ContaPoupanca) c2;
            System.out.println("Sou uma conta poupança!");
        }

        /////////////////////////////////////////////////
        var calcular = new Calcular();// poderia ser um Calcular no lugar do var
        calcular.calcular(3.0);
        calcular.calcular(3.0, 5.0);
        calcular.calcular(3.0, 5.0, 7.0);
    }

    ContaEmpresa ce = new ContaEmpresa(
        1010, 
        "Breno", 
        1000.0, 
        0);

    ContaPoupanca cp = new ContaPoupanca(
        1011, 
        "Roberto", 
        1000.0, 
        0.01);

    System.out.println("Saldo CE: " + ce.getSaldo)
}
