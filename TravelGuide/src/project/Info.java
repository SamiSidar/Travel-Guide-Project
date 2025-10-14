package project;

 abstract class Info {
	    protected int id;
	    protected String name;
	    protected String description;

	    public Info(int id, String name, String description) {
	        this.id = id;
	        this.name = name;
	        this.description = description;
	    }


	    public int getId() { return id; }
	    public String getName() { return name; }

	    public void setId(int id) { this.id = id; }
	    public void setName(String name) { this.name = name; }

	    public abstract String getCategory();
	    public String getDescription() { return description; }
	    public void setDescription(String description) { this.description = description; }
	}
