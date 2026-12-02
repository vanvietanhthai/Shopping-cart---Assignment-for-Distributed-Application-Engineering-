import de.mcc.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WarenHouseManagementTest {
     WarehouseManagementSystem wt = new WarehouseManagementSystem();

     Product p1 = new Product("Beton", ProductCategory.BAUMATERIALIEN,800, ProductUnit.KG,30,TypeOfStorage.NORMAL);
     Product p2 = new Product("Erde",ProductCategory.BAUMATERIALIEN,1000,ProductUnit.KG,20,TypeOfStorage.SAFE_STORAGE);


    @BeforeEach
    public void setUp(){
        wt.addProduct(p1);
        wt.addProduct(p2);
    }

    @Test
    public void showAllProductTest(){
        String s = p1.ProductInfo()+"\n"+p2.ProductInfo()+"\n";
        String r = "System is empty";
        assertEquals(s,wt.showAllProducts());
        wt.removeProduct("Beton");
        wt.removeProduct("Erde");
        assertEquals(r,wt.showAllProducts());
    }

    @Test
    public void addProductTest(){
        Product p3 = new Product("Sand", ProductCategory.BAUMATERIALIEN,800, ProductUnit.KG,30,TypeOfStorage.NORMAL);
        assertEquals(wt.addProduct(p3),p3);
    }

    @Test
    public void addProductAlreadyInSystem(){
        assertNull(wt.addProduct(p1));
    }

    @Test
    public void addProductWithNegativeAmount(){
        Product p3 = new Product("Sand",ProductCategory.BAUMATERIALIEN,0,ProductUnit.KG,20, TypeOfStorage.NORMAL);
        Product p4 = new Product("Stein",ProductCategory.BAUMATERIALIEN,1000,ProductUnit.KG,-20,TypeOfStorage.NORMAL);
        assertNull(wt.addProduct(p3));
        assertNull(wt.addProduct(p4));
        assertNull(wt.addProduct(p1));
    }

    @Test
    public void searchProductTest() {
        assertEquals(wt.searchProduct("Beton"),p1);
    }

    @Test
    public void searchProductNotInSystemTest(){
        assertNull(wt.searchProduct("Harry Poster"));
    }

    @Test
    public void removeProductTest(){
        assertEquals(wt.removeProduct("Beton"),p1);
        assertNull(wt.searchProduct("Beton"));
    }

    @Test
    public void removeProductNotInSystemTest(){
        assertNull(wt.removeProduct("Eier"));
    }

    @Test
    public void searchProductCategoryTest(){
        List<Product> test = new ArrayList<>();
        test.add(p1);
        test.add(p2);
        assertEquals(wt.searchProductCategory(ProductCategory.BAUMATERIALIEN),test);
    }


   @Test
   public void EmptyCategoryTest(){
        assertNull(wt.searchProductCategory(ProductCategory.GESUNDHEIT_UND_SCHOENHEIT));
   }

    @Test
    public void quantityManagementTest(){
       assertEquals(wt.quantityManagement("Beton","+",300),1100);
       assertEquals(wt.quantityManagement("Erde","-",300),700);
    }

    @Test
    public void RemoveMoreThanAmountInSystem(){
        assertNull(wt.quantityManagement("Beton","-",1000));
    }

    @Test
    public void AddOrRemoveNegativeAmountOfProduct(){
        assertNull(wt.quantityManagement("Beton","-",0));
        assertNull(wt.quantityManagement("Beton","+",0));
        assertNull(wt.quantityManagement("Beton","-",-100));
        assertNull(wt.quantityManagement("Beton","+",-100));
    }

    @Test
    public void NotFoundProductInSystemToAddOrRemove(){
        assertNull(wt.quantityManagement("Harry Poster","+",100));
    }

    @Test
    public void monthlyPriceTest(){
        assertEquals(wt.monthlyPrice("Beton"),24000);
        assertEquals(wt.monthlyPrice("Erde"),30000);
    }


}
