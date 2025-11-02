package org.example.enums;

public class enumClass {

    enum Week{
        //all are public static and final members
        //since it is final, so cannot have a child enum
        //type is week
        // these are enum constants

        Monday,tuesday,wednesday,thursday,friday;


   Week(){
       System.out.println("Constructor of " +this);
   } }

    public static void main(String[] args) {
        Week week;
        week =Week.Monday;


        for(Week day: Week.values() )
        {
            System.out.println(day);
        }

        System.out.println(week.ordinal());


    }
}
