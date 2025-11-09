package aula1;

public class ArCondicionado {
	String marca;
	Integer temperaturaAtual;
	private String cor;
	String descricao;
	Boolean ligado;
	
	public void setCor(String corP) {
		cor = corP.toUpperCase();
	}
	
	public String getCor() {
		return cor;
	}
	
	
	ArCondicionado() {
		ligado = true;
	}
	
	void ArCondicionado() {
		
	}

	void ligar() {
		ligado = true;
	}
	
	void desligar() {
		ligado = false;
	}
	
	void aumentarTemperatura() {
		temperaturaAtual++;
	}
	
	void diminuirTemperatura() {
		temperaturaAtual--;
	}
	
	void alterarTemperatura(Integer temperaturaDigitada) {
		temperaturaAtual = temperaturaDigitada;
	}
	
}
