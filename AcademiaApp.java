import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.Scanner;

public class AcademiaApp {    
    public static void main(String[] args) {
        try {
            Conexao conexaoMongo = new Conexao();
            MongoDatabase database = conexaoMongo.getDatabase();
            
            MongoCollection<Document> beneficiosCollection = database.getCollection("beneficios");
            
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.println("\n=== SISTEMA ACADEMIA (MongoDB) ===");
                System.out.println("1. Benefícios");
                System.out.println("2. Planos");
                System.out.println("3. Clientes");
                System.out.println("4. Funcionários");
                System.out.println("5. Telefones");
                System.out.println("6. Cargos");
                System.out.println("7. Manutenções");
                System.out.println("8. Equipamentos");
                System.out.println("9. Relatórios");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");
                
                int opcao = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcao) {
                    case 1 -> new BeneficioCRUD(beneficiosCollection, scanner).menu();
                    // case 2 -> new PlanoCRUD(planosCollection, scanner).menu();
                    // case 3 -> new ClienteCRUD(clientesCollection, scanner).menu();
                    // case 4 -> new FuncionarioCRUD(funcionariosCollection, scanner).menu();
                    // case 5 -> new TelefoneCRUD(telefonesCollection, scanner).menu();
                    // case 6 -> new CargoCRUD(cargosCollection, scanner).menu();
                    // case 7 -> new ManutencaoCRUD(manutencoesCollection, scanner).menu();
                    // case 8 -> new EquipamentoCRUD(equipamentosCollection, scanner).menu();
                    // case 9 -> new Relatorios(database, scanner).menu();
                    case 0 -> { 
                        conexaoMongo.closeConnection();
                        return; 
                    }
                    default -> System.out.println("Opção inválida!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}