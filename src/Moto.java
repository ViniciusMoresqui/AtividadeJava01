public abstract class Moto extends Veiculo{
    int cilindragem;

    @Override
    public void veiculo(String placa, int Ano, String modelo, double valor, int cilindragem) {
        super.veiculo(placa, Ano, modelo, valor);
        this.cilindragem = cilindragem;
    }

    @Override
    double calcularSeguro (){
        return  this.valor * 0.05;
    }

    @Override
    void checarRevisao(){
        if (this.kilometragem > 3000) {
            this.status = "Manutenção";
        }
    }
}
