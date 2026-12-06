
import java.util.Objects;

public class Good{
    private String category;
    private String supplier;
    private String title;
    private int price;
    private GoodStatus status = GoodStatus.IN_STOCK;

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
    public GoodStatus getStatus(){
        return status;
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
        String name = String.valueOf(supplier + " - " + title);
        if(status == GoodStatus.ISSUED){return "[В наличи]" + name;}
        if(status == GoodStatus.WRITTEN_OFF){return  "[Списано]"+name;}
        return name;
    }
    @Override
    public int hashCode() {
        return Objects.hash(supplier, title);
    }
    public void setStatus(GoodStatus status){
        this.status = status;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}