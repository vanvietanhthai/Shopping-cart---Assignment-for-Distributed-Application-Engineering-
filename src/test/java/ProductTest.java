import de.mcc.Product;
import de.mcc.ProductCategory;
import de.mcc.ProductUnit;
import de.mcc.TypeOfStorage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
public class ProductTest {
    Product p1 = new Product("Harry Poster", ProductCategory.BUECHER_UND_MEDIEN,4, ProductUnit.PIECES,2, TypeOfStorage.NORMAL);
    Product p2 = new Product("Fertilizer", ProductCategory.GARTEN_UND_OUTDOOR,88.8,ProductUnit.KG,4.50,TypeOfStorage.SAFE_STORAGE);
    @Test
    public void monthlyStoragePriceTest(){
        assertEquals(8,p1.monthlyStoragePrice());
        assertEquals(599.40,p2.monthlyStoragePrice());
    }
    @Test
    public void productInfoTest(){
        String s = "\n"+p1.getName() + "\nCategory: " + p1.getProductCategory() + "\nQuantity: "
                + p1.getQuantity() +" "+ p1.getUnit() + "\nStorage price per unit: " + p1.getStorage_price_per_unit()+ "€" + "\nType of storage: "+ p1.getTypeOfStorage()
                +"\nMonthly prices: "+p1.monthlyStoragePrice()+"€ ";

        assertEquals(s,p1.ProductInfo());
    }
}
