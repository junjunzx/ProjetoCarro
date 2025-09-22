public class ProjetoCarro {
    public static void main(String[] args) {
        Carro c1 = new Carro();
        Carro c2 = new Carro();
        
        c1.marca = "BMW";
        c1.modelo = "BMW m5";
        c1.ano = 2020;
        
        c2.marca = "Porsche";
        c2.modelo = "Porsche 911 RS";
        c2.ano = 2018;
        
        
        c2.ano = 2023;
        
        
        c1.mostrarInfo();
        c2.mostrarInfo();
        
        
        c1.ligar();
        c2.ligar();
    }
}