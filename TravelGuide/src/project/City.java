package project;

public class City extends Info {
    private int countryId;
    private int rating; // yeni alan
   
    public City(int id, String name,String description, int countryId, int rating) {
        super(id, name, description);
        
        this.countryId = countryId;
        this.rating = rating;
    }

    public int getCountryId() {
        return countryId;
    }

    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    @Override
    public String getCategory() {
        return "City";
    }
}
