package SiteJava;

import java.util.Scanner;

public class contato {
	pagina1 sv = new pagina1();
	sobre sb = new sobre();
	private int opcao;
	private String titulo;
	Scanner sc = new Scanner(System.in);
	public String getTitulo() {
	       System.out.println("           [1] início  [2] Sobre  [3] Consoles  [4] Games  [5] Destaques  [6] Contato ");       
	       System.out.println(" ————————————————————————————————————————————————————————————————————————————————————————————————————————————————\n\n     ———————————————————————————————————————————————————————————————————————\n    | FALE COM A GENTE                               [7](    WhatsApp    )  |");
	       System.out.println("    |                                                                       |\n    | Tire dúvidas, agende manutenção,               [8](    Instagram   )  |");
	       System.out.println("    | doação, negociação ou limpeza                                         |\n    | de periféricos. Estamos prontos para ajudar                           |");
	       System.out.println("     ———————————————————————————————————————————————————————————————————————");
	       opcao = sc.nextInt();
	       while(opcao == 4 || opcao < 0 || opcao > 7) {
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
			case 7:
				System.out.println("[Encaminhado para o WhatsApp]");
				break;
			case 8:
				System.out.println("[Encaminhado para o Instagram]");

			    break;
			    

	       }
		return titulo;
	}
	public void setTitulo(String titulo) {

		this.titulo = titulo;

}
}
