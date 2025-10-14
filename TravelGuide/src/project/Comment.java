package project;

public class Comment {
    private int id;
    private String content;
    private int rating;
    private String targetType; 
    private int targetId;

    public Comment(int id, String content, String targetType, int targetId, int rating) {
        this.id = id;
        this.content = content;
        this.targetType = targetType;
        this.targetId = targetId;
        this.rating = rating;
    }
    public Comment() {
    	
    }
  
   

	public int getId() { return id; }
    public String getContent() { return content; }
    public int getRating() {  return rating == 0 ? 0 : rating; }
    public String getTargetType() { return targetType; }
    public int getTargetId() { return targetId; }

    
    public void setContent(String content) { this.content = content; }
    public void setRating(int rating) { this.rating = rating; }
    public void setTargetType(String targetType) { this.targetType = targetType; }
    public void setTargetId(int targetId) { this.targetId = targetId; }
}
