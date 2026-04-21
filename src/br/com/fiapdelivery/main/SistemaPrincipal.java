package br.com.fiapdelivery.main;

import br.com.fiapdelivery.model.*;

public class SistemaPrincipal {

    public static void main(String[] args) {

        // Criando veículo (polimorfismo)
        Veiculo veiculo = new Caminhao("ABC1234", 1000.0, 4);
        // poderia ser:
        // Veiculo veiculo = new Moto("XYZ9999", 20.0, true);

        // Criando pacote
        Pacote pacote = new Pacote("BR999", 10.5);

        // Criando rota
        Rota rota = new Rota(pacote, veiculo);

        // Executando
        rota.iniciarEntrega();
    }
}