package Models;

public class atividade4 {
    private int numero;

    public atividade4(int numero){
        this.numero = numero;
    }

    public void verificarNumero(){
        if(numero % 2 == 0){
            System.out.println("O número é PAR");
        } else {
            System.out.println("O número é ÍMPAR");
        }
    }
}
