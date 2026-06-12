package Alaor3ads;

public class Main {
	public static void main(String[] args) {

        Carro carro = new Carro();
        Moto moto = new Moto();

        carro.aumentarVelocidade(50);
        moto.aumentarVelocidade(30);

        System.out.println("Velocidade do carro: " + carro.velocidade + " km/h");
        System.out.println("Velocidade da moto: " + moto.velocidade + " km/h");
    }
}
