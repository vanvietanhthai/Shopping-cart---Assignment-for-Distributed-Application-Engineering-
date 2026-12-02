package de.mcc;

import lombok.Getter;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.List;
@Log
@Getter
public class WarehouseManagementSystem {

    private final List <Product> warehouse = new ArrayList<>();

    /**
     *Methode ohne Parameter, die alle Product in der Lager ausgibt */
    public String showAllProducts(){
        String s="";
        if(warehouse.isEmpty()) {
            s = "System is empty";
            log.info(s);
            return s;
        }
        for (Product p: warehouse){
            s += p.ProductInfo()+"\n";
        }
        log.info("\n"+s);
        return s;
    }

    /**
     * Methode mit Parameter @name, um ein Produkt auszusuchen*/
    public Product searchProduct (String name){
        for (Product p: warehouse){
            if(p.getName().equals(name)) {
                p.ProductInfo();
                return p;
            }
        }
        log.info("THERE IS NO SUCH PRODUCT IN THE WAREHOUSE");
        return null;
    }

    /**
     * Methode mit Parameter @productCategory, um alle Produkte der Kategorien anzugeben*/
    public List<Product> searchProductCategory (ProductCategory productCategory){
        List <Product> product_in_this_Category = new ArrayList<>();
        String s = "";
        for (Product p: warehouse){
            if(p.getProductCategory().equals(productCategory))
                product_in_this_Category.add(p);
        }
        if (product_in_this_Category.isEmpty()) {
            log.info("THERE ARE NO PRODUCTS IN THIS CATEGORY");
            return null;
        } else {
            StringBuilder nameOfProduct = new StringBuilder();
            for (Product p: warehouse){
                if(p.getProductCategory()==productCategory) {
                    s+= p.ProductInfo()+"\n";
                }
            }
            log.info("\nTHIS FOLLOWING PRODUCTS ARE IN CATEGORY "+ productCategory+ ":\n "+s);

        }
        return product_in_this_Category;
    }

    /**
     * Methode mit Parameter @product, um ein Produkt in dem Lagersystem hinzufügen */
    public Product addProduct(Product product){
        if(product.getQuantity()<=0){
            log.warning("THE QUANTITY OF PRODUCT CAN NOT BE ZERO OR NEGATIVE");
            return null;
        }
        if(product.getStorage_price_per_unit()<0){
            log.warning("THE MONTHLY STORAGE PRICE OF A PRODUCT CAN NOT BE NEGATIVE");
            return null;
        }

        for (Product p: warehouse){
            if(p.getName().equals(product.getName())) {
                log.warning("This Product is already added in System");
                product.ProductInfo();
                return null;
            }
        }
        warehouse.add(product);
        log.info(product.getName()+ " IS ADDED TO WAREHOUSE SUCCESSFULLY");
        return product;
    }

    /**
     * Methode mit Parameter @name, um ein Produkt entfern*/
    public Product removeProduct(String name){
        Product removedProduct;
        for(Product p : warehouse){
            if(p.getName().equals(name)){
                removedProduct=p;
                warehouse.remove(p);
                log.info(p.getName()+ " IS REMOVED  WAREHOUSE SUCCESSFULLY");
                return removedProduct;
            }
        }
        log.info("THERE ARE NO SUCH PRODUCTS IN WAREHOUSE");
        return null;
    }
    /**
     * Methode mit Parameter @name, @operand, @quantity, um eine bestimme von ein Produkt in dem Lagersystem hinzufügen oder rauszunehmen*/
    public Double quantityManagement (String name, String operand, double quantity){
        if (warehouse.isEmpty()){
            log.info("System is empty");
            return null;
        }
        double newQuantity;
        if(quantity<=0) {
            log.info("THE ADDED/REMOVED AMOUNT OF PRODUCT CAN NOT BE ZERO OR NEGATIVE");
            return null;
        }
        for (Product p: warehouse){
            if (p.getName().equals(name)){
                switch (operand){
                    case "+":
                        p.setQuantity(p.getQuantity()+quantity);
                       log.info(quantity+" "+ p.getUnit()+" "+ p.getName()+ " ADDED TO WAREHOUSE SUCCESSFULLY");
                        newQuantity=p.getQuantity();
                        return newQuantity;
                    case "-":
                        if(p.getQuantity()< quantity) {
                            log.warning("NOT ENOUGH " + p.getName() +" IN WAREHOUSE");
                            return null;
                        }
                        p.setQuantity(p.getQuantity()-quantity);
                        log.info(quantity+" "+ p.getUnit()+" "+p.getName()+ " REMOVED FROM WAREHOUSE SUCCESSFULLY");
                        newQuantity=p.getQuantity();
                        if (p.getQuantity()==0) warehouse.remove(p);
                        return newQuantity;
                }
                break;
            }
        }
        log.info("THERE ARE NO SUCH PRODUCTS IN WAREHOUSE");
        return null;
    }

    /**
     * Methode mit Parameter @product, um ein Produkt in dem Lagersystem hinzufügen */
    public Double monthlyPrice (String name){
        for (Product p: warehouse){
                if(p.getName().equals(name)){log.info(p.getName() + ":"
                    + p.getQuantity() + " " + p.getUnit() + ", Type of storage"+ p.getTypeOfStorage() + ", monthly storage price: " + p.monthlyStoragePrice()+"€");
                return p.monthlyStoragePrice();
            }
        }
        log.info("THERE ARE NO SUCH PRODUCTS IN WAREHOUSE");
        return null;
    }


}
