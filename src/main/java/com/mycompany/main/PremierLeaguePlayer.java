/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Afshana Mim
 */
class PremierLeaguePlayer extends FootballPlayer {

    PremierLeaguePlayer(String name, int goals) {
        super(name, goals);
    }

    @Override
    double calculateGoalRate(int matchesPlayed) {
        return (double) goals / matchesPlayed;
    }
}