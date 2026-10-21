package airport;


public class Airport {
    private int airportId;
    private String airportName;
    private String airportCode;
    private String airportCity;
    private String airportCountry;

    public Airport(int id, String name, String code, String city, String country) {
        this.airportId = id;
        this.airportName = name;
        this.airportCode = code;
        this.airportCity = city;
        this.airportCountry = country;
    }

    // airport id
    public int getAirportId() {
        return airportId;
    }
    public void setAirportId(int airportId) {
        this.airportId = airportId;
    }

    // airportName
    public String getAirportName() {
        return airportName;
    }
    public void setAirportName(String airportName) {
        this.airportName = airportName;
    }

    // airport Code
    public String getAirportCode() {
        return airportCode;
    }
    public void setAirportCode(String airportCode) {
        this.airportCode = airportCode;
    }

    // airport city
    public String getAirportCity() {
        return airportCity;
    }
    public void setAirportCity(String airportCity) {
        this.airportCity = airportCity;
    }

    // airport country
    public String getAirportCountry() {
        return airportCountry;
    }
    public void setAirportCountry(String airportCountry) {
        this.airportCountry = airportCountry;
    }

    // aiport information

    @Override
    public String toString() {
        System.out.println("======================================================");
        return this.airportId + " " + this.airportName + " " + this.airportCode + " " + this.airportCity + " " + this.airportCountry;
    }

}
