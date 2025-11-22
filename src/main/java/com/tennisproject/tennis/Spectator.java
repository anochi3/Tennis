package com.tennisproject.tennis;

public interface Spectator {
    String getStand();
    int getSeatNumber();
    double getTicketPrice();
    void applaud();
    void cheer();
    void boo();
    void sleep();
}