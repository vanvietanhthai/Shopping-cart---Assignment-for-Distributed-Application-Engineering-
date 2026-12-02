package de.mcc;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.java.Log;

@Getter
@Setter
@AllArgsConstructor
@Log
public class Product {
     private String name;
     private ProductCategory productCategory;
     private double quantity;
     private ProductUnit unit;
     private double storage_price_per_unit;
     private TypeOfStorage typeOfStorage;
     public double monthlyStoragePrice(){
          if(this.typeOfStorage == TypeOfStorage.NORMAL) return quantity*storage_price_per_unit;
          else return quantity*(storage_price_per_unit*1.5);
     }


     public String ProductInfo(){
          String s = "\n"+name + "\nCategory: " + productCategory + "\nQuantity: "
                  + quantity +" "+ unit + "\nStorage price per unit: " + storage_price_per_unit+ "€" + "\nType of storage: "+ typeOfStorage
                  +"\nMonthly prices: "+monthlyStoragePrice()+"€ ";
          log.info(s);
          return s;
     }
}
