package org.example;

import java.util.Objects;

public class Good{
    private final String category;
    private final String supplier;
    private final String title;
    private final int price;

    public Good(String _category,String _supplier,String _title,int _price){
        this.category = _category;
        this.supplier = _supplier;
        this.title = _title;
        this.price = _price;
    }
    public String getCategory(){
        return category;
    }
    public String getSupplier(){
        return supplier;
    }
    public String getTitle(){
        return title;
    }
    public int getPrice(){
        return price;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){return true;}
        if (obj == null || getClass() != obj.getClass()) return false;
        Good other = (Good)obj;
        return this.supplier.equals(other.supplier) && this.title.equals(other.title);
    }

    @Override
    public String toString() {
        return String.valueOf(supplier + " - " + title);
    }
    @Override
    public int hashCode() {
        return Objects.hash(supplier, title);
    }
}
