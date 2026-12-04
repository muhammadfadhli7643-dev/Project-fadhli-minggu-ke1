package com.juaracoding;

public class Day2 {

    public static void main(String[] args) {

        boolean result = 5 > 6;
        System.out.println(result);

        String getAlertMassage = "login berhasil";
        String alertMassage = getAlertMassage;

        if (alertMassage != null && alertMassage.equalsIgnoreCase("berhasil")) {
            System.out.println("tes pass");
        } else {
            System.out.println("tes faild");
        }

    }

}
