package SiteJava;

import java.util.Scanner;

public class consoles {
	pagina1 sv = new pagina1();
	sobre sb = new sobre();
	games gm = new games();
	destaques dt = new destaques();
	
	private int opcao;
	private String titulo;
	Scanner sc = new Scanner(System.in);
	public String getTitulo() {
	       System.out.println("           [1] início  [2] Sobre  [3] Consoles  [4] Games  [5] Destaques  [6] Contato ");       
	       System.out.println(" ————————————————————————————————————————————————————————————————————————————————————————————————————————————————\n\n      |ESCOLHA SUA PLATAFORMA");
	       System.out.println("\n      |Novos, seminovos e usados, com procedência e garantia da loja.                 [7]|Falar no Whatsapp|\n\n      |Consoles atuais\n —————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————\n");
	       System.out.println("             [8]|PlayStation|               [9]|Xbox|               [10]|Nintendo|               [11]|PC Gamer|\n");
	       System.out.println("\n      |Consoles retrôs\n —————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————————\n");
	       System.out.println("           [12]|Super Nintendo| [retrô]        [13]|Mega Drive| [retrô]        [14]|Atari 2600| [retrô]       [15]|Playstation 1| [retrô]\n");
	       System.out.println(" ----------------------------------------------------------------------------------------------------------------------------------\n|                                                                                                                                  |\n| SEMINOVOS E USADOS. Também trabalhamos com consoles e acessórios de segunda mão, revisados e com procedência. Chame no WhatsApp  |\n| para saber o que temos em estoque.                                                                                               |\n|                                                                                                                                  |\n ----------------------------------------------------------------------------------------------------------------------------------\n");
	       opcao = sc.nextInt();
	       while(opcao == 3 || opcao < 0 || opcao > 15) {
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
			case 4:
				gm.getTitulo();
				break;
			case 5:
				dt.getTitulo();
				break;
			case 6:
				new contato().getTitulo();
				break;
			case 7:
				System.out.println("[Encaminhado para o WhatsApp]");
				break;
			case 8:
				System.out.println("[Encaminhado para o WhatsApp]\n Eu procuro um PlayStation 5");
				break;
			case 9:
				System.out.println("[Encaminhado para o WhatsApp]\n Eu procuro um Xbox Series");
				break;
			case 10:
				System.out.println("[Encaminhado para o WhatsApp]\n Eu procuro um Nintendo Switch");
				break;
			case 11:
				System.out.println("[Encaminhado para o WhatsApp]\n Eu procuro um PC Gamer");
				break;
			case 12:
				System.out.println("[Encaminhado para o WhatsApp]\n Eu procuro um Super Nintendo");
				break;
			case 13:
				System.out.println("[Encaminhado para o WhatsApp]\n Eu procuro um Mega Drive");
				break;
			case 14:
				System.out.println("[Encaminhado para o WhatsApp]\n Eu procuro um Atari 2600");
				break;
			case 15:
				System.out.println("[Encaminhado para o WhatsApp]\n Eu procuro um PlayStation 1");
				break;
				
	       }
		return titulo;
	}
	public void setTitulo(String titulo) {

		this.titulo = titulo;

}
}
