package project;

import project.Info;

public class Food extends Info {
	    private int cityId;

	    public Food(int id, String name, String description, int cityId) {
	        super(id, name, description);
	        this.cityId = cityId;
	    }
	    public String getFood(String selectedCity) {
	    	return name;
	    }
	    
	    public String getDescription() { return description; }
	    public void setDescription(String description) { this.description = description; }
	    public int getCityId() { return cityId; }
	    public void setCityId(int cityId) { this.cityId = cityId; }
	    
	    
	    @Override
	    public String getCategory() {
	        return "Food";
	    }
	}


