public class Movie extends Product{
    private String director;

    public Movie(){

    }

    public Movie(String name, double price, String director){
        super(name, price);
        this.director = director;
    }

    public String getDirector(){
        return director;
    }

    public void setDirector(String director){
        this.director = director;
    }

    public double getDiscount(){
        return (getPrice() - getPrice() * 0.10);
    }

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

