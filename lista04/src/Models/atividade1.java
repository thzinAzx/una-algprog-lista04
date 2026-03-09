package Models;

import com.sun.security.jgss.GSSUtil;

public class atividade1 {

    private int anoNascimento;
    private int anoAtual;

    public atividade1(int anoNascimento, int anoAtual) {
        this.anoNascimento = anoNascimento;
        this.anoAtual = anoAtual;
    }

    public  int calcularIdade(){
        try{
            if(anoNascimento > anoAtual)
                throw new Exception("Resultado negativo! Favor colocar uma data de nascimento menor do que a atual");

            return anoAtual - anoNascimento;

        }
        catch (Exception e){
          System.out.println(e.getMessage());
          return -1;
        }
    }

    public void verificarIdade(){
        if(calcularIdade() > 18){
            System.out.println("Acesso permitido!");
        }
        else{
            System.out.println("Acesso Negado: Usuário menor de idade!");
        }
    }

}
