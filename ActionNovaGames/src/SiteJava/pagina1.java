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
	     System.out.println("\n[9] Sair");
			casoDeNav2 = sv.nextInt();
			while(casoDeNav2 <= 1 || casoDeNav2 >= 10) {
				casoDeNav2 = sv.nextInt();
			}
	            
			switch (casoDeNav2) {
			case 9:
				System.out.println("Você saiu do site.");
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
     System.out.println("\n[9] Sair");
		casoDeNav = sc.nextInt();
		while(casoDeNav <= 1 || casoDeNav >= 10) {
			casoDeNav = sc.nextInt();
		}
            
		switch (casoDeNav) {
		case 9:
			System.out.println("Você saiu do site.");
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


