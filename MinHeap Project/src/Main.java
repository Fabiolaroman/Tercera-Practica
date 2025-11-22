import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MinHeap<Integer> heap = new MinHeap<>();

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> insertValue();
                case "2" -> removeMin();
                case "3" -> peekMin();
                case "4" -> showHeap();
                case "5" -> heapifyFromInput();
                case "6" -> demoExample();
                case "0" -> exit = true;
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== MENÚ MinHeap ===");
        System.out.println("1 - Insertar valor");
        System.out.println("2 - Eliminar mínimo");
        System.out.println("3 - Ver mínimo");
        System.out.println("4 - Mostrar heap");
        System.out.println("5 - Heapify desde lista");
        System.out.println("6 - Demo");
        System.out.println("0 - Salir");
        System.out.print("Elija una opción: ");
    }

    private static void insertValue() {
        System.out.print("Ingrese un valor entero: ");
        try {
            int x = Integer.parseInt(scanner.nextLine().trim());
            heap.insert(x);
            System.out.println("Insertado. Heap: " + heap);
        } catch (Exception e) {
            System.out.println("Valor inválido.");
        }
    }

    private static void removeMin() {
        Integer min = heap.eliminarMin();
        if (min == null) {
            System.out.println("Heap vacío.");
        } else {
            System.out.println("Mínimo eliminado: " + min);
            System.out.println("Heap: " + heap);
        }
    }

    private static void peekMin() {
        Integer min = heap.peek();
        if (min == null) {
            System.out.println("Heap vacío.");
        } else {
            System.out.println("Mínimo actual: " + min);
        }
    }

    private static void showHeap() {
        System.out.println("Heap interno: " + heap);
    }

    private static void heapifyFromInput() {
        System.out.print("Ingrese valores separados por espacios: ");
        try {
            String[] parts = scanner.nextLine().trim().split("\\s+");
            List<Integer> list = new ArrayList<>();
            for (String p : parts) list.add(Integer.parseInt(p));
            heap.heapify(list);
            System.out.println("Heap construido: " + heap);
        } catch (Exception e) {
            System.out.println("Entrada inválida.");
        }
    }

    private static void demoExample() {
        List<Integer> demoList = List.of(9, 4, 7, 1, 3, 6);
        heap.heapify(demoList);
        System.out.println("Demo heapify: " + heap);

        System.out.println("Extrayendo valores:");
        while (!heap.isEmpty()) {
            System.out.println(heap.eliminarMin());
        }
    }
}
