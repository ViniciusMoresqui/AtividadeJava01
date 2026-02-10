public abstract class Caminhao extends Veiculo{
    Double capCarga;
    Double CargaAcumulada;

    @Override
    public void veiculo(String placa, int Ano, String modelo, double valor, Double capCarga, Double CargaAcumulada) {
        super.veiculo(placa, Ano, modelo, valor);
        this.CargaAcumulada = CargaAcumulada;
        this.capCarga = capCarga;
    }

    @Override
    double calcularSeguro (){
        return (this.valor * 0.02) + (this.capCarga * 50);
    }

    @Override
    void checarRevisao(){
        if(this.kilometragem >= 10000 || this.CargaAcumulada > 500){
            this.status = "manutenção";
        }
    }



}
