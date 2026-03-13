
public class Statement {

    private String paragraph;
    // private String Word;
    
    public Statement(String s){
         paragraph = s;
       
    }

    public int getCount(String word){

    int count = 0;
    String trimmedPara = paragraph.trim();
    int pl = trimmedPara.length(); 
    int wl = word.length();

    if(wl > pl){
        return 0; 
    }
    if(pl == wl && trimmedPara.substring(0, wl).equals(word)){
        return 1;
    }
    if(trimmedPara.substring(0, wl).equals(word)){
        count++;
    }
    if(trimmedPara.substring(pl- wl).equals(word) 
         && trimmedPara.charAt(pl - wl - 1) == ' '){
        count++;
    }
    
    for(int i = wl; i < pl - wl; i++ ){
        if(trimmedPara.substring(i, i + wl).equals(word)
        && trimmedPara.charAt(i+wl) == ' '
        && trimmedPara.charAt(i-1) == ' '){
            count++;
        }
    }
    return count;
}

}
