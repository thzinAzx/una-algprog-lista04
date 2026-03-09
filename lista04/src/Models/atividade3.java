package Models;

public class atividade3 {
    private double nota1;
    private double nota2;

    public atividade3(double nota1, double nota2) {
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public void verificarSituacao(){
        double media = (nota1 + nota2) / 2;

        System.out.println("Média: " + media);

        if(media >= 7){
            System.out.println("Aprovado");
        }
        else if(media >= 5){
            System.out.println("Recuperação");
        }
        else{
            System.out.println("Reprovado");
        }
    }
}
