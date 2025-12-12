package edu.mce.john.mobile;
import edu.mce.john.mobile.models.Mobile;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Mobile myMobile = new Mobile();

        myMobile.setId(1l);
        myMobile.setBrand("Samsung");
        myMobile.setModel("S 24 Ultra");
        myMobile.setYear_launched(2024);
        myMobile.setPrice(49800.00);

        System.out.println("My Mobile:");

        System.out.println(myMobile);

        Mobile friendMobile = new Mobile(2l,"Apple","IPhone 16",2023,125000.00);

        System.out.println(friendMobile);
    }
}