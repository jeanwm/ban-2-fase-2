import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import java.util.Scanner;

public class BeneficioCRUD {
    private MongoCollection<Document> collection;
    private Scanner scanner;
    
    public BeneficioCRUD(MongoCollection<Document> collection, Scanner scanner) {
        this.collection = collection;
        this.scanner = scanner;
    }
    
    public void menu() {
        while (true) {
            System.out.println("\n=== BENEFÍCIOS (MongoDB) ===");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Atualizar");
            System.out.println("4. Deletar");
            System.out.println("5. Voltar");
            System.out.print("Escolha: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> atualizar();
                case 4 -> deletar();
                case 5 -> { return; }
                default -> System.out.println("Opção inválida!");
            }
        }
    }
    
    private void cadastrar() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        Document beneficio = new Document("nome", nome)
                .append("descricao", descricao);
        
        collection.insertOne(beneficio);
        System.out.println("Benefício cadastrado com sucesso!");
    }
    
    private void listar() {
        MongoCursor<Document> cursor = collection.find().iterator();
        
        if (!cursor.hasNext()) {
            System.out.println("Nenhum benefício cadastrado.");
            return;
        }
        
        while (cursor.hasNext()) {
            Document doc = cursor.next();
            ObjectId id = doc.getObjectId("_id");
            String nome = doc.getString("nome");
            String descricao = doc.getString("descricao");
            
            System.out.printf("ID: %s | Nome: %s | Descrição: %s\n",
                id.toString(), nome, descricao);
        }
        cursor.close();
    }
    
    private void atualizar() {
        System.out.print("ID do benefício a atualizar: ");
        String idString = scanner.nextLine();
        
        try {
            ObjectId id = new ObjectId(idString);
            
            // Verifica se o documento existe
            Document existing = collection.find(new Document("_id", id)).first();
            if (existing == null) {
                System.out.println("Benefício não encontrado!");
                return;
            }
            
            System.out.print("Novo nome: ");
            String nome = scanner.nextLine();
            System.out.print("Nova descrição: ");
            String descricao = scanner.nextLine();
            
            Document updateDoc = new Document("$set", 
                new Document("nome", nome)
                    .append("descricao", descricao));
            
            UpdateResult result = collection.updateOne(new Document("_id", id), updateDoc);
            
            if (result.getModifiedCount() > 0) {
                System.out.println("Benefício atualizado com sucesso!");
            } else {
                System.out.println("Nenhuma alteração realizada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println("ID inválido!");
        }
    }
    
    private void deletar() {
        System.out.print("ID do benefício a deletar: ");
        String idString = scanner.nextLine();
        
        try {
            ObjectId id = new ObjectId(idString);
            DeleteResult result = collection.deleteOne(new Document("_id", id));
            
            if (result.getDeletedCount() > 0) {
                System.out.println("Benefício deletado com sucesso!");
            } else {
                System.out.println("Benefício não encontrado!");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println("ID inválido!");
        }
    }
}