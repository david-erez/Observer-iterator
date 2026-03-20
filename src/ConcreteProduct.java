import java.util.ArrayList;
import java.util.List;

public class ConcreteProduct implements Agregator{
    public List<Product> productList;

    public ConcreteProduct() {
        this.productList = new ArrayList<>();
    }

    public void addProduct(Product p){
        productList.add(p);
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void removeProduct(Product p){
        productList.remove(p);
    }

    @Override
    public Iterator<Product> getIterator() {
        return new ProductIterator(this, true);
    }

    @Override
    public Iterator<Product> getReverseIterator() {
        return new ProductIterator(this, false);
    }
}
