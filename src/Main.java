import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static Cargo cargo = null;
    public static String response;
    public static HashMap<String, Cargo> shipments = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);
        Warehouse<Cargo> warehouse = new Warehouse<>();
        int i = 0;
        boolean isStop = false;
        ShipmentStatus status = ShipmentStatus.PENDING;
        String id;
        double weight = 0;
        double insuranceFees = 0;
        String responseTypeCargo = "";
        String responseToStop;
        String filePath = "shipping_logs.txt";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String nowDateTime;
        String line;
        Thread thread;
        Runnable myRunnable = new Runnable() {
            @Override
            public void run() {
                try {
                    cargo.status = ShipmentStatus.SHIPPING;
                    Thread.sleep(10000);
                    cargo.status = ShipmentStatus.DELIVERED;
                    shipments.put(response, cargo);
                } catch (InterruptedException e) {
                    System.out.println("Shipping interuppted!");
                }
            }
        };


        try (FileWriter writer = new FileWriter(filePath)) {
            while (!isStop) {
                while (!responseTypeCargo.equals("electronic") && !responseTypeCargo.equals("food")) {
                    System.out.print("What's Cargo you want to add Electronic or Food: ");
                    responseTypeCargo = scanner.nextLine().toLowerCase();
                }
                System.out.print("Enter the weight: ");
                while (weight <= 0) {
                    weight = scanner.nextDouble();
                    if (!(weight > 0)) {
                        throw new InvalidWeightException("Weight must be greater than zero!");
                    }
                }
                if (responseTypeCargo.equals("electronic")) {
                    while (insuranceFees <= 0) {
                        System.out.print("Enter insurance fees: ");
                        insuranceFees = scanner.nextDouble();
                        if (!(insuranceFees > 0)) {
                            System.out.println("Insurance Fees must be greater than zero!");
                        }
                    }
                    id = "E" + i++;
                    cargo = new ElectronicsCargo(status, id, weight, insuranceFees);
                    warehouse.addShipment(cargo);
                    shipments.put(id, cargo);

                } else {
                    id = "F" + i++;
                    cargo = new FoodCargo(status, id, weight);
                    warehouse.addShipment(cargo);
                    shipments.put(id, cargo);
                }
                nowDateTime = LocalDateTime.now().format(formatter);
                writer.append(nowDateTime).append(" | ").append(String.valueOf(cargo)).append("\n");

                System.out.print("Enter Y letter to continue adding or Enter to stop: ");
                scanner.nextLine();
                responseToStop = scanner.nextLine().toUpperCase();
                if (!responseToStop.equals("Y")) {
                    isStop = true;
                }

                responseTypeCargo = "";
                weight = 0;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("Something wrong during adds Cargos");
        } finally {
            System.out.println("Adding ended successfully");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            System.out.println("All shipements from file:");
            System.out.println("     Date & Time    | Id | Weight | Status | Insurance Fees");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("Something went wrong!");
        }


        System.out.print("Enter id of Cargo you want to ship: ");
        response = scanner.nextLine().toUpperCase();
        if (shipments.containsKey(response)) {
            cargo = shipments.get(response);
            thread = new Thread(myRunnable);
            thread.start();
            thread.join();
        }
        else {
            System.out.println("ID not found");
        }
        System.out.println("Id | Weight | Status | Insurance Fees");
        for(String k : shipments.keySet()){
            System.out.println(shipments.get(k));
        }



        scanner.close();
    }
}