package ExercicioClasseAbs;

public class TermostatoSmart implements DispositivoLigavel, SensorTemperatura{
    private boolean ligado = false;
    //metodos DispositivoLigavel
    @Override
    public void ligar() {
        ligado = true;
        System.out.println("Dispositivo ligado");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("Dispositivo desligado");
    }
    //metodo SensorTemperatura
    @Override
    public double lerTemperatura() {
        if(ligado){
            System.out.println("Termostato ligado");
            return 0;
        } else{
            System.out.println("Termostato desligado, temperatura ambiente");
            return 27.5;
        }
    }
}
