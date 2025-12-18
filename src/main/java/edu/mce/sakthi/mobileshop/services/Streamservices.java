package edu.mce.sakthi.mobileshop.services;

import edu.mce.sakthi.mobileshop.models.Mobile;
import edu.mce.sakthi.mobileshop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;


public class Streamservices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public Streamservices(){
        repo = new MobileRepository();
        scan= new Scanner(System.in );
        mobiles= repo.readMobiles();

    }
    public void showAllMobiles(){
        for(int index =0;index<mobiles.size();index++)
            System.out.println(mobiles.get(index));
   }
    public void fliterMobilesByBrand(){
        String brand;
        System.out.println("Enter Brand to Fliter:");
        brand=scan.nextLine();

    }
}


