public class Car {
    String brand;
    String engine;
    double price;
    public Car(String brand,String engine,double price){
        this.brand=brand;
        this.engine=engine;
        this.price=price;
    }
    public void printCarData(){
        System.out.println("brand:"+brand);
        System.out.println("engine:"+engine);
        System.out.println("price:"+price);
    }
}
