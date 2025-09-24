/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.JOptionPane;
/**
 *
 * @autor Matheus Brito Martins Moreira
 */
public class IfElseSituations {
    public static void main(String[] args) {
                System.out.print("Bem-vindo(a) à zona de testes."); // Mostra mensagem na tela
        int numero = 0; // Criei a variável
        String numero2;
         System.out.print("Primeiro teste: Adivinhe o número"); // Introdução ao primeiro desafio
        // Loop até o usário acertar
        do {
            numero2 = JOptionPane.showInputDialog(null, "O número é entre 1 a 20"); // Mostra a mensagem na tela e recebe um Input.
            numero = Integer.parseInt(numero2); // parseInt foi necessário ser usado para transformar String do "JOptionPane" para int.
            if (numero == 7) // Se o usuário acertar
                System.out.println("Você acertou o número. Parabéns."); // Mostra os dois "println" juntos na tela
            if (numero >= 8) // Se o número for maior ou igual a 8
                System.out.print("Ainda não,");
            if (numero <= 6) // Se o número for menor ou igual a 6
                System.out.print("Ainda não,");
            if (numero != 7) // Se o número for diferente de 7
                System.out.println(" você errou o número"); // Mostra essas duas mensagens juntas na tela
            if (numero > 7) // Se o número for maior do que 7
                System.out.print("O número é mais baixo, tente novamente"); // Mostra essa única mensagem na tela
                 else if (numero < 7) // Se o número for menor do que 7
                System.out.print("O número é mais alto, tente novamente");
        } while (numero != 7); // Tudo isto enquanto for diferente de 7 
    }
    }