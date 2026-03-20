public class ProductIterator implements Iterator<Product>{
    private ConcreteProduct collection;
    private boolean reverse;
    private int position;

    public ProductIterator(ConcreteProduct collection, boolean reverse) {
        this.collection = collection;
        this.reverse = reverse;
        this.position = reverse ? collection.getProductList().size() -1 : 0;
    }

    @Override
    public boolean hasNext() {
        if(this.reverse){
            return this.position >= 0;
        }else{
            return  this.position <this.collection.getProductList().size();
        }
    }

    @Override
    public Product next() {
        Product p =this.collection.getProductList().get(this.position);
        this.position +=this.reverse ? -1 : 1;
        return p;
    }
}
