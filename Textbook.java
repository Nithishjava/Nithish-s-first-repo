public class Textbook extends Book{
    
    int editionNumber;
    
    public Textbook(String title, double price, int editionNumber){
        
        super(title, price);
        this.editionNumber = editionNumber;
        
        
    }
}