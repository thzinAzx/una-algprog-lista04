package Models;

public class atividade2 {
    private int velocidade;
    private int multa;

    public atividade2(int velocidade){
        this.velocidade = velocidade;
    }

    public void calcularMulta(){
        if(this.velocidade > 80){
            this.multa = ((velocidade - 80) * 7);
            System.out.println("Você está acima do limite permitido! Multa a pagar: " + this.multa);
        }
        else{
            System.out.println("Boa viagem!");
        }
    }
}
