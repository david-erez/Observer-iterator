//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
ConcreteAgent agent = new ConcreteAgent();
Auctioneer a = new AutionerA();
Product productA = new Product ("mesa", 34432);
Product productb = new Product ("Pintura", 34543);
Product productc = new Product ("Jarron", 5312);

ConcreteProduct cp = new ConcreteProduct();
    cp.addProduct(productA);
    cp.addProduct(productb);
    cp.addProduct(productc);
    System.out.println("normal");
Iterator<Product> pro = cp.getIterator();
while (pro.hasNext()){
    System.out.println( pro.next());
}
agent.subscribe(a);

agent.bidUp(50);

}
