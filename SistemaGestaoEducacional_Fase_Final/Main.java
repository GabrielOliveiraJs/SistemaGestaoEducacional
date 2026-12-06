import repository.EducacionalRepository;
import service.EducacionalService;
import ui.Menu;

public class Main {

  public static void main(String[] args) {
    System.out.println("====================================");
    System.out.println(" EDUCONNECT");
    System.out.println(" SISTEMA DE GESTÃO EDUCACIONAL");
    System.out.println(" FASE FINAL - SISTEMA CONSOLIDADO");
    System.out.println("====================================");

    // Identificação do estudante
    System.out.println("Estudante: Gabriel de Oliveira Pinto");

    // Inicialização das camadas
    EducacionalRepository repository = new EducacionalRepository();

    EducacionalService service = new EducacionalService(repository);

    Menu menu = new Menu(service);

    System.out.println("\n--- INICIALIZAÇÃO DO SISTEMA ---");

    System.out.println("Camada model: inicializada.");
    System.out.println("Camada repository: inicializada.");
    System.out.println("Camada service: inicializada.");
    System.out.println("Camada ui: inicializada.");

    // Carregamento dos dados iniciais
    System.out.println("\n--- PREPARAÇÃO DOS DADOS ---");

    service.carregarDadosExemplo();

    System.out.println("\nSistema inicializado com sucesso!");

    // Inicia o menu interativo
    menu.iniciar();
  }
}
