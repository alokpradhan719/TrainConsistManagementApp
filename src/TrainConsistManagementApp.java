import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("UC13 - Performance Comparison (Loops vs Streams)");
        System.out.println("=================================================");


        List<Bogie> bogies = new ArrayList<>();

        for (int i = 0; i < 100000; i++) {
            bogies.add(new Bogie("Sleeper", 72));
            bogies.add(new Bogie("AC Chair", 56));
            bogies.add(new Bogie("General", 90));
            bogies.add(new Bogie("First Class", 24));
        }


        long startLoop = System.nanoTime();

        List<Bogie> loopResult = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.capacity > 60) {
                loopResult.add(b);
            }
        }

        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;


        long startStream = System.nanoTime();

        List<Bogie> streamResult = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;


        System.out.println("\nFiltered Bogies Count (Loop): " + loopResult.size());
        System.out.println("Filtered Bogies Count (Stream): " + streamResult.size());

        System.out.println("\nExecution Time (Loop): " + loopTime + " ns");
        System.out.println("Execution Time (Stream): " + streamTime + " ns");


        if (loopResult.size() == streamResult.size()) {
            System.out.println("\nResult: Both approaches produce SAME output ✅");
        } else {
            System.out.println("\nResult: Mismatch in outputs ❌");
        }

        System.out.println("\nUC13 performance comparison completed...");
    }
}