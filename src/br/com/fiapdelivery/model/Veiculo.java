package br.com.fiapdelivery.model;

public class Veiculo {
	
	    private String placa;
	    private double capacidadeCarga;

	    public Veiculo(String placa, double capacidadeCarga) {
	        this.placa = placa;
	        this.capacidadeCarga = capacidadeCarga;
	    }

	    public String getPlaca() { 
	    	return placa; }
	    
	    public double getCapacidadeCarga() { 
	    	return capacidadeCarga; }
	}