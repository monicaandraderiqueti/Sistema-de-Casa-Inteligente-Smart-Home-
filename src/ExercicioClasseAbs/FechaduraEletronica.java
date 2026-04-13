package ExercicioClasseAbs;

import java.util.Objects;

public class FechaduraEletronica implements Autenticavel, DispositivoLigavel{
    private boolean destravar = false;
    private String senhainserida = "12345";

    //metodos Autenticavel
    @Override
    public void validarAcesso(String senha) {
        if(Objects.equals(senhainserida, senha)){
            System.out.println("acesso liberado!");
            destravar = true;
        } else {
            System.out.println("Senha incorreta");
        }
    }
    //metodos DispositivoLigavel
    @Override
    public void ligar() {
        if(destravar){
            System.out.println("Fechadura eletrônica destrancada");
        } else {
            System.out.println("Acesso negado");
        }
    }
    @Override
    public void desligar() {
        destravar = false;
        System.out.println("Fechadura eletrônica trancada");
    }
}
