package SiteJava;

import java.util.Scanner;

public class games {
	pagina1 sv = new pagina1();
	sobre sb = new sobre();
	private int opcao;
	private String titulo;
	Scanner sc = new Scanner(System.in);
	public String getTitulo() {
	       System.out.println("[0] Sair           [1] início  [2] Sobre  [3] Consoles  [4] Games  [5] Destaques  [6] Contato ");       
	       System.out.println(" ————————————————————————————————————————————————————————————————————————————————————————————————————————————————\n\n      |ENCONTRE SEU PRÓXIMO UNIVERSO");
	       System.out.println("\n      |Escolha um estilo e peça indicações de títulos para a sua plataforma.           \n");
	       System.out.println("           [7]|Ação|                [8]|Aventura|                [9]|Esporte|               [10]|Corrida|        \n");
	       opcao = sc.nextInt();
	       while(opcao == 4 || opcao < 0 || opcao > 10) {
	    	   opcao = sc.nextInt();
	       }
	       switch (opcao) {
	       case 0:
	    	   break;
			case 1:
				sv.getTitulo();
				break;
			case 2:
				sb.getTitulo();
				break;
			case 3:
				   new consoles().getTitulo();
				break;
			case 5:
				new destaques().getTitulo();
				break;
			case 6:
				new contato().getTitulo();
				break;
			case 7:
				System.out.println("[Encaminhado para o WhatsApp]\nQuero jogos de Ação");
				break;
			case 8:
				System.out.println("[Encaminhado para o WhatsApp]\nQuero jogos de Aventura.");
				break;
			case 9:
				System.out.println("[Encaminhado para o WhatsApp]\nQuero jogos de Esporte.");
			break;
			case 10:
				System.out.println("[Encaminhado para o WhatsApp]\nQuero jogos de Corrida.");
	       break;
	       }
		return titulo;
	}
	public void setTitulo(String titulo) {

		this.titulo = titulo;

}
}
