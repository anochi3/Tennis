package com.tennisproject.tennis;

public enum Surface {
    PLEXICUSHION("Melbourne"),
    CLAY("Paris"),
    GRASS("London"),
    DECOTURF("New York");
    
    private final String city;
    
    Surface(String city) { this.city = city; }
    public String getCity() { return city; }
    
    public static Surface fromCity(String city) {
        for (Surface s : values()) {
            if (s.city.equalsIgnoreCase(city)) return s;
        }
        return CLAY;
    }
}