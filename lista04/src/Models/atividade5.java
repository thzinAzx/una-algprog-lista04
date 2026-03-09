package Models;

public class atividade5 {
    private int lado1;
    private int lado2;
    private int lado3;

    public atividade5(int lado1, int lado2, int lado3){
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public void analisarTriangulo(){

        if(lado1 + lado2 > lado3 &&
                lado1 + lado3 > lado2 &&
                lado2 + lado3 > lado1){

            if(lado1 == lado2 && lado2 == lado3){
                System.out.println("Triângulo Equilátero");
            }
            else if(lado1 == lado2 || lado1 == lado3 || lado2 == lado3){
                System.out.println("Triângulo Isósceles");
            }
            else{
                System.out.println("Triângulo Escaleno");
            }

        } else {
            System.out.println("Os valores não formam um triângulo.");
        }
    }
}
