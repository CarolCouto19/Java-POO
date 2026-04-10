// sistema de veiculos - 4 pilares da POO em Java
//-uma locadora de veiculosprecisa calcular o valor da diaria de diferentes tipos de veiculos (carro e moto). Cada tipo
//tem seu proprio calculo
//
//
//PILAR 1 - abtração
//modelar apenas o que importa: marca, modelo, ano, placa, preço base.
//meTODO calcularDiaria()
//abstrato pois cada veiculo tera sua propria diaria (calculo)

abstract class Veiculo {
    private String marca;
    private String modelo;
    private int ano;
    private String placa;
    private double precoBase;

    public Veiculo (String marca, String modelo, int ano, String placa, double precoBase) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.placa = placa;
        this.precoBase = precoBase;


    }

    ///  metodo abstrato - cada subtipo define o calculo
    public abstract double caulcularDiaria();

    //Pilar 2 - encapsulamneto
    // modificadores via getters setters
    // o setter de precobase tem validação: não aceita valores negativos

    public String getMarca(){
        return marca;

    }

    public String getModelo(){
        return modelo;
    }

    public int getplaca;() {
        return placa;
    }

    public String getano(){
        return ano;
    }

    public double getprecoBase (){
        return precoBase;
    }

    public void setPrecoBase(double precoBase){
        if(precoBase < 0){
            System.out.println("Erro: preço não pode ser negativo");
            return;
        }

        this.precoBase = precoBase;
    }

    public String toString() {
        return marca + " " + modelo + " (" + ano + ")";
    }
}

// PILAR 3 - HERANÇA
// Carro e Moto herdam tudo de Veiculo, mas cada um adiciona
// seus próprios atributos e implementa calcularDiaria() do seu jeito.

//CARRO -> qtdPortas (atributo)
// método calcularDiaria -> se qtdPortas >= 4 então acréscimo de 20%


abstract class Carro extends Veiculo {
    private int quantidadePortas;

    public Carro(String marca, String modelo, int ano, String placa, double precoBase, int quantidadePortas) {
        super(marca, modelo, ano, placa, precoBase);
        this.quantidadePortas = quantidadePortas;
    }
}
}
