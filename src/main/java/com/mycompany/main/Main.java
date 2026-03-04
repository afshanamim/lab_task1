/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author Afshana Mim
 */
public class Main {

    public static void main(String[] args) {

       
        LaLigaPlayer p1 = new LaLigaPlayer("Messi", 30);
        PremierLeaguePlayer p2 = new PremierLeaguePlayer("Ronaldo", 25);

       
        p1.setSalary(5500000);
        p2.setSalary(4800000);

        p1.showDetails("LaLiga", 28);
        p2.showDetails("Premier League", 27);
    }
}