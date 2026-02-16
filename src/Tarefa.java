import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author giovani
 */

public class Tarefa {
    public static void main(String args[]) {
        List<Pessoas> lista = new ArrayList<>();
        lista.add(new Pessoas("Giovani", "M"));
        lista.add(new Pessoas("Gabriela", "F"));
        lista.add(new Pessoas("Giovana", "F"));
        lista.add(new Pessoas("Gabriel", "M"));

        List<Pessoas> mulheres = lista.stream().filter(p -> p.getGenero().equalsIgnoreCase("F")).collect(Collectors.toList());
        List<Pessoas> homens = lista.stream().filter(p -> p.getGenero().equalsIgnoreCase("M")).collect(Collectors.toList());

        System.out.println("Lista de Mulheres:");
        mulheres.forEach(m -> System.out.println("- " + m.getNome()));

        System.out.println("\nLista de Homens:");
        homens.forEach(h -> System.out.println("- " + h.getNome()));
    }

}
