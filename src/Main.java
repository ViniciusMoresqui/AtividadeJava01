public class Main {
    public static void main(String[] args) {
        System.out.println("--- Sistema Rota Segura: Controle de Frota ---");

        Caminhao truck = new Caminhao() {
            @Override
            public void veiculo(String placa, int Ano, String modelo, double valor, int cilindragem) {
            }
        };

        truck.veiculo("ABC-1234", 2022, "Volvo FH", 400000.0, 40.0, 450.0);


        Moto motoca = new Moto() {
            @Override
            public void veiculo(String placa, int Ano, String modelo, double valor, Double capCarga, Double CargaAcumulada) {
            }
        };
        motoca.veiculo("XYZ-9999", 2024, "Honda CB", 25000.0, 500);


        System.out.println("Seguro da Moto (5%): R$ " + motoca.calcularSeguro());
        System.out.println("Seguro do Caminhao (2% + R$50/t): R$ " + truck.calcularSeguro());

        System.out.println("\n--- Simulando Viagens ---");

        truck.CargaAcumulada += 60;
        truck.registrarRota(100);

        if (truck.status.equals("manutenção")) {
            System.out.println("Alerta: Caminhao atingiu limite de carga (>500t) e foi para manutencao!");
        }


        truck.registrarRota(50);
    }
}