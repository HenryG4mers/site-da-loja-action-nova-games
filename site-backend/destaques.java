package SiteJava;

import java.util.Scanner;

public class destaques {
	pagina1 sv = new pagina1();
	sobre sb = new sobre();
	private int opcao;
	private String titulo;
	Scanner sc = new Scanner(System.in);
	public String getTitulo() {
	       System.out.println("           [1] início  [2] Sobre  [3] Consoles  [4] Games  [5] Destaques  [6] Contato ");       
	       System.out.println(" ————————————————————————————————————————————————————————————————————————————————————————————————————————————————\n\n      |EM DESTAQUE NA LOJA");
	       System.out.println("\n      |Escolhas certeiras para elevar sua experiência.\n      |Consulte preço e disponibilidade no WhatsApp           \n");
	       System.out.println("         |Controle 8Bitdo Ultimate 2C|               |Console Nintendo Switch 2|                   |Headset Redragon Zeus Lite|               \n");
	       System.out.println("           Resposta precisa e pegada                Desempenho para os lançamentos               Áudio imersivo e microfone nítido           ");
	       System.out.println("        confortável para sessões longas.               em um formato portátil.                         para jogar em equipe.");
	       System.out.println("           [7] (Quero saber mais)                      [8] (Quero saber mais)                         [9] (Quero saber mais)"); 
	       opcao = sc.nextInt();
	       while(opcao == 5 || opcao < 0 || opcao > 9) {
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
			case 4:
				new games().getTitulo();
				break;
			case 6:
				new contato().getTitulo();
				break;
			case 7:
				System.out.println("[Encaminhado para o WhatsApp]\nQuero saber mais sobre o Controle 8Bitdo Ultimate 2C!");
			    break;
			case 8:
				System.out.println("[Encaminhado para o WhatsApp]\nQuero saber mais sobre o Console Nintendo Switch 2!");
				break;
			case 9: 
				System.out.println("[Encaminhado para o WhatsApp]\nQuero saber mais sobre o Headset Redragon Zeus Lite");
				break;
	       }
	       
		return titulo;
	}
	public void setTitulo(String titulo) {

		this.titulo = titulo;

}
}
