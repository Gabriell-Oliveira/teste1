package aula1;

public class UsaArCondicionado {
	public static void main(String[] args) {
		new ArCondicionado();
		ArCondicionado a1 = new ArCondicionado();
		ArCondicionado a2 = a1;
		
//		a1.cor = "Preto";//antigamente
		a1.setCor("Preto");

//		System.out.println(a2.cor);//antigamente
		System.out.println(a2.getCor());
	}
}
