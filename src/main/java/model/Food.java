package model;

public abstract class Food implements Discountable {
    protected int amount; //количество
    protected double price; //цена
    protected boolean isVegetarian; //является ли продукт вегетарианским

    public int getAmount(){
        return amount;
    }

    public double getPrice(){
        return price;
    }

    public boolean isVegetarian(){
        return isVegetarian;
    }

    //скида по умолчанию
    public double getDiscount(){
        return 0;
    }

}

