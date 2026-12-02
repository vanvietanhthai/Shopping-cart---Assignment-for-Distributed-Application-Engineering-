package de.mcc;
import lombok.extern.java.Log;
import java.util.Scanner;

@Log
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        WarehouseManagementSystem warehouseManagementSystem = new WarehouseManagementSystem();
        boolean running = true;
        System.out.println("\nWELCOME TO WAREHOUSE MANAGEMENT SYSTEM :))");

        while(running){
        log.warning("\n____________________________________________________________________________________________"+
                "\nPlease chose one of following options "+
                "\n1.Show all product in the warehouse "+
                "\n2.Search a product with name "+
                "\n3.Show all product of one category "+
                "\n4.Add one product into warehouse system "+
                "\n5.Remove one product from warehouse system "+
                "\n6.Add a certain amount of a product into warehouse system "+
                "\n7.Remove a certain of a product from warehouse system "+
                "\n8.Show monthly storage price of a product "+
                "\n9.Exit"+
                "\n********************************************************************************");
            String input = scanner.nextLine();
        switch (input) {
            case "1":
                warehouseManagementSystem.showAllProducts();
                break;
            case "2":
                log.warning("Please enter the name of product: ");
                String input2 = scanner.nextLine().trim().toUpperCase();
                warehouseManagementSystem.searchProduct(input2);
                break;
            case "3":
                ProductCategory input3; //Enums
                while (true) {
                    try {
                        log.warning("\nCategory:\n    ELEKTRONIK,\n" +
                                "    LEBENSMITTEL,\n" +
                                "    HAUSHALTSWAREN,\n" +
                                "    KLEIDUNG_UND_ACCESSOIRES,\n" +
                                "    BAUMATERIALIEN,\n" +
                                "    GESUNDHEIT_UND_SCHOENHEIT,\n" +
                                "    BUECHER_UND_MEDIEN,\n" +
                                "    SPIELZEUG_UND_SPIELE,\n" +
                                "    SPORT_UND_FREIZEIT,\n" +
                                "    GARTEN_UND_OUTDOOR");
                        log.warning("Please enter the category of the new product: ");
                        String input3_1 = scanner.nextLine().trim().toUpperCase().replace(" ","_");
                        input3 = ProductCategory.valueOf(input3_1);
                        warehouseManagementSystem.searchProductCategory(input3);
                        break;
                    } catch (IllegalArgumentException e) {
                        log.warning("Invalid category entered. Please enter a valid category of the product.");
                    }
                }
                break;
            case "4":
                log.warning("Please enter the name of the new product: ");
                String input4 = scanner.nextLine().trim().toUpperCase();
                ProductCategory input5; //Enums
                while (true) {
                    try {
                        log.warning("\nCategory:\n    ELEKTRONIK,\n" +
                                "    LEBENSMITTEL,\n" +
                                "    HAUSHALTSWAREN,\n" +
                                "    KLEIDUNG_UND_ACCESSOIRES,\n" +
                                "    BAUMATERIALIEN,\n" +
                                "    GESUNDHEIT_UND_SCHOENHEIT,\n" +
                                "    BUECHER_UND_MEDIEN,\n" +
                                "    SPIELZEUG_UND_SPIELE,\n" +
                                "    SPORT_UND_FREIZEIT,\n" +
                                "    GARTEN_UND_OUTDOOR");
                        log.warning("Please enter the category of the new product: ");
                        String input5_1 = scanner.nextLine().trim().toUpperCase().replace(" ","_");
                        input5 = ProductCategory.valueOf(input5_1);
                        break;
                    } catch (IllegalArgumentException e) {
                        log.warning("Invalid category entered. Please enter a valid category of the product.");
                    }
                }
                ProductUnit input7;
                while (true) {
                    log.warning("Chose the unit of product (KG/PIECES): ");
                    try {
                        String input7_1 = scanner.nextLine().trim().toUpperCase();
                        input7 = ProductUnit.valueOf(input7_1);
                        break;
                    } catch (IllegalArgumentException e) {
                        log.warning("Invalid Unit entered. Please enter a valid Unit of the product.");
                    }

                }
                double input6;
                int input6_1;
                while (true) {
                    log.warning("Please enter the quantity of the new product: ");
                    try {
                        if(input7==ProductUnit.KG){
                            input6 = Double.parseDouble(scanner.nextLine());
                            break;}
                        if(input7==ProductUnit.PIECES){
                            input6_1 = Integer.parseInt(scanner.nextLine());
                            input6 = input6_1;
                            break;
                        }
                    } catch (Exception e) {
                        log.warning("Uncorrected Syntax, try again");
                    }
                }

                double input8;
                while (true) {
                    log.warning("Please enter the monthly storage price per unit: ");
                    try {
                        input8 = Double.parseDouble(scanner.nextLine());
                        break;
                    } catch (Exception e) {
                        log.warning("Uncorrected Syntax, try again");
                    }
                }
                TypeOfStorage input10; //Enums
                while (true) {
                    try {
                        log.warning("\nType of Storage:"
                                        +"\n    NORMAL"
                                        +"\n    COOLING"
                                        +"\n    SAFE STORAGE"
                                        +"\nPlease enter the type of the storage: ");
                        String input10_1 = scanner.nextLine().trim().toUpperCase().replace(" ","_");
                        input10 = TypeOfStorage.valueOf(input10_1);
                        break;
                    } catch (IllegalArgumentException e) {
                        log.warning("Invalid type of storage entered. Please enter a valid type of the storage");
                    }
                }
                Product newProduct = new Product(input4, input5, input6, input7, input8, input10);
                warehouseManagementSystem.addProduct(newProduct);
                break;
            case "5":
                log.warning("Please enter the name of product: ");
                String input16 = scanner.nextLine().trim().toUpperCase();
                warehouseManagementSystem.removeProduct(input16);
                break;
            case "6":
                log.warning("Please enter the name of the product: ");
                String input11 = scanner.nextLine().trim().toUpperCase();
                double input12;
                while (true) {
                    log.warning("Please enter the amount of product: ");
                    try {
                        input12 = Double.parseDouble(scanner.nextLine());
                        break;
                    } catch (Exception e) {
                        log.warning("Uncorrected Syntax, try again");
                    }
                }
                warehouseManagementSystem.quantityManagement(input11, "+", input12);
                break;
            case "7":
                log.warning("Please enter the name of the product: ");
                String input13 = scanner.nextLine().trim().toUpperCase();
                double input14;
                while (true) {
                    log.warning("Please enter the amount of product: ");
                    try {
                        input14 = Double.parseDouble(scanner.nextLine());
                        break;
                    } catch (Exception e) {
                        log.warning("Uncorrected Syntax, try again");
                    }
                }
                warehouseManagementSystem.quantityManagement(input13, "-", input14);
                break;
            case "8":
                log.warning("Please enter the name of the product: ");
                String input15 = scanner.nextLine().trim().toUpperCase();
                warehouseManagementSystem.monthlyPrice(input15);
                break;
            case "9":
                running = false;
                log.warning("Bye bye :((");
                break;
            default: log.warning("Please chose a valid option");
                break;
        }
        }
    }
}