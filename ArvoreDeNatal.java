public class ArvoreDeNatal {
    public static void main(String[] args) {
        int altura = 10; // Defina o tamanho da árvore aqui

        // Parte das folhas (triângulo)
        for (int i = 0; i < altura; i++) {
            // Imprime os espaços para centralizar a árvore
            for (int j = 0; j < altura - i - 1; j++) {
                System.out.print(" ");
            }
            // Imprime os asteriscos (quantidade ímpar: 1, 3, 5...)
            for (int k = 0; k < (2 * i + 1); k++) {
                System.out.print("*");
            }
            System.out.println(); // Pula para a próxima linha
        }

        // Parte do tronco
        for (int i = 0; i < 2; i++) { // Altura do tronco
            for (int j = 0; j < altura - 2; j++) {
                System.out.print(" ");
            }
            System.out.println("###"); // Largura do tronco
        }
    }
}