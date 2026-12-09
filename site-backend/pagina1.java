package SiteJava;
import java.util.Scanner;
public class pagina1 {
	private String titulo;
	Scanner sv = new Scanner(System.in);
	public void getTitulo() {
		int casoDeNav2;
		sobre sb = new sobre();
		consoles cs = new consoles();
		games gm = new games();
		destaques dt = new destaques();
		contato ct = new contato();
		
		
		
		
	    System.out.println("           [1] início  [2] Sobre  [3] Consoles  [4] Games  [5] Destaques  [6] Contato ");       System.out.println(" ————————————————————————————————————————————————————————————————————————————————————————————————————————————————\n\n           Seu próximo nível começa aqui");
	     System.out.println("  Consoles, jogos e atendimento de verdade do lançamento ao retrô\n");
	     System.out.println("[7] Explorar consoles  [8] Conhecer a loja");
			casoDeNav2 = sv.nextInt();
			while(casoDeNav2 < 0 || casoDeNav2 >= 9) {
				casoDeNav2 = sv.nextInt();
			}
	            
			switch (casoDeNav2) {
			case 0:
		    	   break;
			case 2:
				sb.getTitulo();
				break;
			case 3:
				cs.getTitulo(); 
				break;
			case 4:
				gm.getTitulo();
				break;
			case 5:
				dt.getTitulo();
				break;
			case 6:
				ct.getTitulo();
				break;
			case 7:
				cs.getTitulo();
				break;
			case 8:
				sb.getTitulo();
			break;
			}
			}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub 
	Scanner sc = new Scanner(System.in);
		sobre sb = new sobre();
		consoles cs = new consoles();
		games gm = new games();
		destaques dt = new destaques();
		contato ct = new contato();
       int casoDeNav;

       System.out.println("           [1] início  [2] Sobre  [3] Consoles  [4] Games  [5] Destaques  [6] Contato ");       System.out.println(" ————————————————————————————————————————————————————————————————————————————————————————————————————————————————\n\n           Seu próximo nível começa aqui");
     System.out.println("  Consoles, jogos e atendimento de verdade do lançamento ao retrô\n");
     System.out.println("[7] Explorar consoles  [8] Conhecer a loja");
		casoDeNav = sc.nextInt();
		while(casoDeNav < 0 || casoDeNav >= 9) {
			casoDeNav = sc.nextInt();
		}
            
		switch (casoDeNav) {
		case 0:
	    	   break;
		case 2:
			sb.getTitulo();
			break;
		case 3:
			cs.getTitulo();
			break;
		case 4:
			gm.getTitulo();	
			break;
		case 5:
			dt.getTitulo();
			break;
		case 6:
			ct.getTitulo();
			break;
		case 7:
			cs.getTitulo();
			break;
		case 8:
			sb.getTitulo();
		break;
		
		}
		}
	
}


