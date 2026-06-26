package classeEncapsulamento.ex1;

import java.util.Scanner;

public class ContaBancaria{
    private double saldo;
    private double chequeEspecial;
    private  double limiteEspecial;
    private double saldoDevedor;


    public void criarConta(){
        System.out.println("Insira o valor inicial para criar a sua conta: ");
        Scanner input = new Scanner(System.in);
        double valorinicial = input.nextDouble();

        this.saldo = valorinicial;

        if(valorinicial <= 500){
          this.chequeEspecial = 50; //   - Se o valor depositado na criação da conta for de R$500,00 ou menos o cheque especial deve ser de R$50,00
        }else{
            this.chequeEspecial = valorinicial*0.5; //- Para valores acima de R$500,00 o cheque especial deve ser de 50% do valor depositado;
        }
        // valor fixo/máximo do cheque especial
        this.limiteEspecial = this.chequeEspecial;

        System.out.printf("\nConta criada: saldo atual: %.2f R$ e cheque especial: %.2f R$ \n", this.saldo, this.chequeEspecial);
    }

    public void consultarSaldo(){
        System.out.printf("\nSaldo atual: %.2f R$ \n", saldo);
    }

    public void consultarChequeEspecial(){
        System.out.printf("\nValor do cheque especial: %.2f R$ \n", chequeEspecial);
    }

    public void depositarDinheiro(){
        Scanner sc = new Scanner(System.in);
        System.out.println("\nInforme o valor do depósito (apenas números e vírgula, ex. 10,50): ");
        double valorDeposito = sc.nextDouble();
        this.saldo += valorDeposito;
        System.out.printf("\nDepósito de: %.2f R$ realizado, o seu saldo agora é de: %.2f R$\n", valorDeposito, this.saldo);
    }



    public boolean debitarValor(double valor){
        //saldo indisponivel
        if (valor > (this.saldo + this.chequeEspecial)){
            return false;
        }

        //saldo normal cobre tudo
        if (valor <= this.saldo){
            this.saldo -= valor;
        }
        //use saldo e entre no cheque especial
        else{
            double valorRetiradoCheque = valor - this.saldo;
            this.saldo = 0;
            this.chequeEspecial -= valorRetiradoCheque;
        }

        

        return true;


    }

    public void sacarDinheiro(){
        Scanner sc = new Scanner(System.in);
        System.out.println("\nInforme o valor do saque (apenas números e vírgula, ex. 10,50): ");
        double valorSaque = sc.nextDouble();

        if (valorSaque > (this.saldo + this.chequeEspecial)){
            System.out.println("Saldo insuficiente para esta operacao");
        }

        if (valorSaque <= this.saldo){
            this.saldo -= valorSaque;
            System.out.printf("Saque realizado! Saldo atual: %.2f R$\n", this.saldo);
        } else if (valorSaque > this.saldo && valorSaque <= this.saldo + this.chequeEspecial) {
            double saldoEspecial = this.saldo + this.chequeEspecial;
            saldoEspecial -= valorSaque;
            this.saldo = 0;
            this.chequeEspecial = saldoEspecial;
            System.out.printf("\nquantidade disponível em saldo é: %.2f R$, e no cheque especial é: %.2f R$ \n", this.saldo, this.chequeEspecial);
        } else if (valorSaque > this.saldo && valorSaque > this.saldo + this.chequeEspecial) {
            System.out.printf("\nSaldo insuficiente, quantidade disponível em saldo é: %.2f R$, e no cheque especial é: %.2f R$ \n", this.saldo, this.chequeEspecial);
        }
    }

    public void pagarBoleto(){
        Scanner sc = new Scanner(System.in);
        System.out.println("\nInforme o valor do boleto (apenas números e vírgula, ex. 10,50): ");
        double valorBoleto = sc.nextDouble();
    }

    public void verificarChequeEspecial(){
        if (this.chequeEspecial < this.limiteEspecial){
            double valorUsado = this.limiteEspecial-this.chequeEspecial;
            System.out.printf("Você está usando %.2f R$ do seu cheque especial. Limite disponível restante: %.2f \n", valorUsado, this.chequeEspecial);
        }
        else{
            System.out.printf("Você não está usando o cheque especial. Total disponível: %.2f R$ \n", this.chequeEspecial);
        }
    }

}

