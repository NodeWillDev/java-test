import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ArquivoUtil {

    public static void salvarLivros(List<Livro> livros, String arquivo) {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(arquivo))) {

            for (Livro livro : livros) {
                writer.write(livro.toString());
                writer.newLine();
            }

            System.out.println("Arquivo salvo!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}