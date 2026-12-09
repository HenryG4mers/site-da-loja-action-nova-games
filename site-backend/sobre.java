package SiteJava;
import java.util.Scanner;

public class sobre {
	pagina1 sv = new pagina1();
	private int opcao;
	private String titulo;
	Scanner sc = new Scanner(System.in);
	public String getTitulo() {
	       System.out.println("           [1] início  [2] Sobre  [3] Consoles  [4] Games  [5] Destaques  [6] Contato ");       System.out.println(" ————————————————————————————————————————————————————————————————————————————————————————————————————————————————\n\n                                              Games conectam, a gente aproxima.");
	       System.out.println("                                              A Action Nova Games combina curadoria, conversa honesta e paixão por\n                                              todas as gerações. Você conta o que procura e a gente indica o que faz\n                                              sentido para o seu bolso e o seu jeito de jogar.\n");
	       System.out.println("                                              |                                      |\n                                              |  Consoles atuais                     |  Consoles retrôs\n                                              |                                      |\n                                              |  Lançamentos das principais marcas.  |  Clássicos revisados e testados\n                                              |                                      |\n                                                \n                                                 [7]|Falar no Whatsapp|");
	       System.out.println("");
	       opcao = sc.nextInt();
	       while(opcao == 2 || opcao < 0 || opcao > 7) {
	    	   opcao = sc.nextInt();
	       }
	       switch (opcao) {
	       case 0:
	    	   break;
			case 1:
				sv.getTitulo();
				break;
			case 3:
			    new consoles().getTitulo();
				break;
			case 4:
				new games().getTitulo();
				break;
			case 5:
				new destaques().getTitulo();
				break;
			case 6:
				new contato().getTitulo();
				break;
			case 7:
			System.out.println("[Encaminhado para o WhatsApp]");
			break;
	       }
		return titulo;
	}
	public void setTitulo(String titulo) {

		this.titulo = titulo;

}
}