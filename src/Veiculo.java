public abstract class Veiculo {

     String placa;
     int Ano;
     String modelo;
     double kilometragem;
     double valor;
     String status = "disponivel";

    public void veiculo (String placa, int Ano, String modelo, double valor) {
        this.placa = placa;
        this.Ano = Ano;
        this.modelo = modelo;
        this.valor = valor;
    }

    public abstract void veiculo(String placa, int Ano, String modelo, double valor, int cilindragem);

    public abstract void veiculo(String placa, int Ano, String modelo, double valor, Double capCarga, Double CargaAcumulada);

    abstract double calcularSeguro();

    abstract void checarRevisao();

    void registrarRota(double distancia) {
        if (this.status.equals("manutencao")) {
            System.out.println("BLOQUEADO: Veículo em manutenção! [cite: 21]");
            return;
        }
        this.kilometragem += distancia;
        checarRevisao(); // Dispara o alerta automático [cite: 22]
    }

}
