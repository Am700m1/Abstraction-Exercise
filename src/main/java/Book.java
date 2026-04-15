public class Book extends Product{
    private String author;

    public Book(){

    }

    public Book(String name, double price, String author){
        super(name, price);
        this.author = author;
    }

    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public double getDiscount(){
        return (getPrice() - getPrice() * 0.15);
    }

//    Extra:
//    retail
//    wholesale
    public double pricing(int quantity){
        if(quantity <= 2){
            return quantityTotalPrice(quantity);
        }else if(quantity == 3){
//             buy two, get 1 free
            return quantityTotalPrice(quantity-1);
        }else if(quantity <= 10){
            return quantityTotalPrice((int) (quantity/1.6));
        }else{
            return quantityTotalPrice(quantity / 2);
        }
    }

    private double quantityTotalPrice(int quantity){
        return getPrice() * quantity;
    }
}
