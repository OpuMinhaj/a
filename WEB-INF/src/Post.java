import java.sql.Timestamp;

public class Post{
    private String userName;
    private String content;
    private Timestamp createdAt;

    public Post(String userName,String content,Timestamp createdAt){
        this.userName=userName;
        this.content=content;
        this.createdAt=createdAt;
    }

    public String getUserName(){
        return userName;
    }
    public String getContent(){
        return content;
    }
    public Timestamp getCreatedAt(){
        return createdAt;
    }
}