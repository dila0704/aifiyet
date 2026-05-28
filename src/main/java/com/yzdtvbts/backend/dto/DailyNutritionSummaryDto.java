package com.yzdtvbts.backend.dto;

public class DailyNutritionSummaryDto {
    private int toplamKalori;
    private double toplamProtein;
    private double toplamKarbonhidrat;
    private double toplamYag;

    public int getToplamKalori() { return toplamKalori; }
    public void setToplamKalori(int toplamKalori) { this.toplamKalori = toplamKalori; }

    public double getToplamProtein() { return toplamProtein; }
    public void setToplamProtein(double toplamProtein) { this.toplamProtein = toplamProtein; }

    public double getToplamKarbonhidrat() { return toplamKarbonhidrat; }
    public void setToplamKarbonhidrat(double toplamKarbonhidrat) { this.toplamKarbonhidrat = toplamKarbonhidrat; }

    public double getToplamYag() { return toplamYag; }
    public void setToplamYag(double toplamYag) { this.toplamYag = toplamYag; }
}
