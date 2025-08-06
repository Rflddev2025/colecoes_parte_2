import java.util.ArrayList;
import java.util.Scanner;

public class GruposPorSexo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> grupoMasculino = new ArrayList<>();
        ArrayList<String> grupoFeminino = new ArrayList<>();

        String continuar;

        do {
            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o sexo (M/F): ");
            String sexo = scanner.nextLine().trim().toUpperCase();

            if (sexo.equals("M")) {
                grupoMasculino.add(nome);
            } else if (sexo.equals("F")) {
                grupoFeminino.add(nome);
            } else {
                System.out.println("Sexo inválido. Use 'M' para masculino ou 'F' para feminino.");
            }

            System.out.print("Deseja adicionar outra pessoa? (S/N): ");
            continuar = scanner.nextLine().trim().toUpperCase();
        } while (continuar.equals("S"));

        System.out.println("\n--- Grupo Masculino ---");
        for (String nome : grupoMasculino) {
            System.out.println(nome);
        }

        System.out.println("\n--- Grupo Feminino ---");
        for (String nome : grupoFeminino) {
            System.out.println(nome);
        }

        scanner.close();
    }
}

