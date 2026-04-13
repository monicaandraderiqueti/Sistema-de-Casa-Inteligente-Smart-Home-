package ExercicioClasseAbs;

public class TesteTermostato {
    public static void main(String[] args){
        FechaduraEletronica fechadura = new FechaduraEletronica();
        fechadura.ligar(); //negado
        fechadura.validarAcesso("12345");
        fechadura.ligar(); //acesso liberado
        fechadura.desligar(); //trancando fechadura

        TermostatoSmart smart = new TermostatoSmart();
        smart.ligar();
        System.out.println("Temperatura: " + smart.lerTemperatura());
        smart.desligar();
    }
}
