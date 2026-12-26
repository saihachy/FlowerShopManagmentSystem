
import java.io.*;
import java.util.ArrayList;

public class DataManager {

    public static ArrayList<Buyer> buyers = new ArrayList<>();
    public static ArrayList<Flower> flowers = new ArrayList<>();
    public static ArrayList<Orders> orders = new ArrayList<>();

    private static final String BUYER_FILE = "buyer.dat";
    private static final String FLOWER_FILE = "flower.dat";
    private static final String ORDER_FILE = "orders.dat";

    public static void loadData() {
        buyers = loadFile(BUYER_FILE);
        flowers = loadFile(FLOWER_FILE);
        orders = loadFile(ORDER_FILE);
    }

    @SuppressWarnings("unchecked")
    private static <T> ArrayList<T> loadFile(String fileName) {

        File file = new File(fileName);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                 new ObjectInputStream(new FileInputStream(file))) {

            return (ArrayList<T>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    private static void saveFile(String fileName, Object data) {

        try (ObjectOutputStream output =
                 new ObjectOutputStream(new FileOutputStream(fileName))) {

            output.writeObject(data);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveBuyers() {
        saveFile(BUYER_FILE, buyers);
    }

    public static void saveFlowers() {
        saveFile(FLOWER_FILE, flowers);
    }

    public static void saveOrders() {
        saveFile(ORDER_FILE, orders);
    }
}
