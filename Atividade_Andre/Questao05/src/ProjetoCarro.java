public class ProjetoCarro {
    public static void main(String[] args) throws Exception {
         Carro carro1 = new Carro();
        Carro carro2 = new Carro();

      
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2020;

        
        carro2.marca = "Honda";
        carro2.modelo = "Civic";
        carro2.ano = 2019;

  
        carro2.modelo = "Civic Touring";
        carro2.ano = 2021;

       
        System.out.println("=== Dados do Carro 1 ===");
        carro1.mostrarInfo();

        System.out.println("\n=== Dados do Carro 2 (atualizado) ===");
        carro2.mostrarInfo();

        System.out.println("\nLigando os carros...");
        carro1.ligar();
        carro2.ligar();
    }
}