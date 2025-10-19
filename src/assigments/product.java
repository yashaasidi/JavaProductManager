package assigments;

public class product {
    //add attributes
    String id ;
    String name;
    double price;
     double discount;

product(String pro_id,String pro_name,  double pro_price, double pro_discount){
   this. id=pro_id;
   this. name=pro_name;
    this.price=pro_price;
    this.discount=pro_discount;

}
//gettermethos
public  String getId(){
    return id;
    }
    public  String getName(){
    return  name;

    }
    public double getPrice(){
    return price;

    }
    public double getDiscount(){
    return discount;
    }

    //creating method calculate the price after discount

    public double priceafterDiscount(){
    double discountedprice= price-(price*discount/100);
        return  discountedprice;

    }
    public double finalPrice(){
    double afterdiscount=priceafterDiscount();
    double vat =afterdiscount*5/100;
    double finalprice=afterdiscount+vat;
    return finalprice;

    }


}
