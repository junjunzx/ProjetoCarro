public class Carro {
    String marca;
    String modelo;
    int ano;
    
    void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Ano: " + ano);
    }
    
    void ligar() {
        System.out.println("O carro " + modelo + " está ligado!");
    }
}
