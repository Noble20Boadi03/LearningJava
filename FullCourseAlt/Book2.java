
public class Book2 {
    private String title;
    private String author;


    public Book2(String title, String author){
          this.title = title;
          this.author = author;
    }

    public String toString(){
        return String.format("%s by %s", this.title, this.author);  
       }
    public String getTitle(){
            return this.title;
        }
    public String getAuthor(){
            return this.author;
        }

}
