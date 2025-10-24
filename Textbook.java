public class Textbook extends Book{
    
    int editionNumber;
    
    public Textbook(String title, double price, int editionNumber){
        
        super(title, price);
        this.editionNumber = editionNumber;
        
    }
    public String getBookInfo(){
        
        return super.getBookInfo() + " - " + editionNumber;
    }
    public int getEdition(){
        return editionNumber;
    }
    public boolean canSubstituteFor(Textbook substitute){
        if(substitute.equals(super.getTitle()) && substitute.getEdition() == getEdition()){
            return true;
        }else{
            return false;
        }
    }
}