/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Afshana Mim
 */
abstract class FootballPlayer {

    String name;
    int goals;
    private double monthlySalary;

    abstract double calculateGoalRate(int matchesPlayed);

    public FootballPlayer(String name, int goals) {
        this.name = name;
        this.goals = goals;
    }

    public void setSalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

   
    public double getSalary() {
        return monthlySalary;
    }

    public void showDetails(String league, int matchesPlayed) {
        System.out.println("Name: " + name);
        System.out.println("League: " + league);
        System.out.println("Goals Scored: " + goals);
        System.out.println("Salary: " + monthlySalary);
        System.out.println("Goal Rate: " + calculateGoalRate(matchesPlayed));
        System.out.println();
    }
}
