package com.juaracoding.learnjava;

import java.util.Scanner;

public class App 
{
    public static void main( String[] args )
    {

        Scanner input = new Scanner(System.in);

        String user = "meisa"; 
        int pinATM = 2001;
        int saldo = 500000;


        while (true) {
        System.out.println( "Welcome to ATM Center" );
        System.out.printf( "Username = ");
        String usernameString = input.nextLine();

        System.out.printf("Pin = ");
        int pin = input.nextInt(); 

        if (usernameString.equals(user) && pin == pinATM)  { 
            System.out.println("Selamat Datang di ATM Center");

            int menu;
            do {
            System.out.println("===== MENU ATM =====");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. Keluar");

             System.out.printf("Mau interaksi menu yang mana? = ");
             menu = input.nextInt(); 

                        if (menu == 1) {
                            System.out.println("Your saldo is = " + saldo);
                            // cek saldo
                        } 
                        else if (menu == 2) {
                            System.out.printf("Mau setor berapa? = ");
                            int setor = input.nextInt(); 
                            // setor
                            saldo = saldo + setor;
                            System.out.println("Total saldo anda = " + saldo); 

                        } 
                        else if (menu == 3) {
                            System.out.printf("Mau tarik berapa berapa? = ");
                            int tarik = input.nextInt(); 
                            // tarik
                            saldo = saldo - tarik;
                            System.out.println("Total saldo anda " + saldo); 
                        } 
                
                       else if (menu == 4) {
                        System.out.println("Terimakasih sudah memakai ATM kami");
                    }

                } while (menu != 4);

            } else {
                System.out.println("Username atau PIN salah");
            }

            input.close();
        }
    }
}