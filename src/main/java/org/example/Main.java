package org.example;

public class Main {
    public static void main(String[] args) {

        String day = "ორშაბათი";

        switch (day){
            case "ორშაბათი" :
                System.out.println("პირველი სამუშაო დღე");

            case "სამშაბათი" :
                System.out.println("მეორე სამუშაო დღე");


            case "ოთხშაბათი" :
                System.out.println("მესამე სამუშაო დღე");



            case "ხუთშაბათი" :
                System.out.println("მეოთხე სამუშაო დღე");


            case "პარასკევი" :
                System.out.println("მეხუთე სამუშაო დღე");


            default:
                System.out.println("შაბათ - კვირა");
        }


    }
}