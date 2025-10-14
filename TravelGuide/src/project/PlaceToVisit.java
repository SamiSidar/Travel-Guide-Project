package project;

public class PlaceToVisit extends Info {

    private int cityId;

    public PlaceToVisit(int id, String name, String description, int cityId) {
        super(id, name, description); 
        this.cityId = cityId;
    }

    public int getCityId() {
        return cityId;
    }

    public void setCityId(int cityId) {
        this.cityId = cityId;
    }

    @Override
    public String getCategory() {
        return "PlaceToVisit";
    }
}
