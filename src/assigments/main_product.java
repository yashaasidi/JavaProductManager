package assigments;

public class main_product {
    public static void main(String[] args) {
        product p1= new product("p1","laptop",250,10);
        product p2=new product("p2","mobile",300,15);



        printCalculation(p1);
        System.out.println();
        printCalculation(p2);


    }
    private static void printCalculation(product p){
        double original =p.getPrice();
        double afterdiscount=p.priceafterDiscount();
        double discountamount=original-afterdiscount;
        double vatamount = afterdiscount*5.0/100.0;
        double final_price = p.finalPrice();

        System.out.println("product Id : " + p.getId() + " | name :" + p.getName() );
        System.out.println("original price : " + original);
        System.out.println("discount  " + " " + discountamount );
        System.out.println("price after discount " + "  " + afterdiscount);
        System.out.println("vat" + " " + vatamount);
        System.out.println("final price " + " "+ final_price);
    }
}
