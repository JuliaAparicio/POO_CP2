package br.com.fiapdelivery.model;

public class Rota {
    
    private Pacote pacote;
    private Veiculo veiculo;
    
    public Rota(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }
    
    public void iniciarEntrega() {
        // Verificação lógica: o veículo aguenta o peso?
        if (pacote.getPeso() <= veiculo.getCapacidadeCarga()) {
            System.out.println("Iniciando rota...");
            System.out.println("Levando pacote " + pacote.getCodigo() + " no veiculo " + veiculo.getPlaca());
            pacote.atualizarStatus("Em trânsito");
        } else { 
        	System.out.println("ERRO: O peso do pacote (" + pacote.getPeso() + "kg) excede a capacidade do veículo (" + veiculo.getCapacidadeCarga() + "kg)!");
        }
    }
}
