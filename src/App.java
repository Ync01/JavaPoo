public class App {
    public static void main(String[] args) {
        Celular celularA = new Celular();

        celularA.nome = "Iphone";
        celularA.polegadas = 6.1;
        celularA.armazenamento = 256;
        celularA.SO = "IOS";

        System.out.printf("O %s tem %.2f polegadas, um armazenamento de %dgb e o Sistema operacional é %s", celularA.nome, celularA.polegadas,  celularA.armazenamento, celularA.SO);
    }
}
