class Eletronico{
    void ligar(){
        System.out.println("O aparelho está ligado.");
    }
}

class Smartphone extends Eletronico{
    void tirarFoto(){
        System.out.println("Foto tirada com sucesso!");
    }
}