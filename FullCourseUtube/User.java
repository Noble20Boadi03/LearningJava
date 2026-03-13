import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

public class User {
    public String name;
    public LocalDate birthDay;
    public ArrayList<Book> books = new ArrayList<Book>();

    public void borrow(Book book) {
        this.books.add(book);
    }

    public int age() {
        int age = Period.between(this.birthDay, LocalDate.now()).getYears();

        return age;
    }
}

































// import java.util.ArrayList;
// import java.util.Comparator;

// class tuts2 {
//     public static void main(String[] args){
//         ArrayList<Integer> numbers = new ArrayList<Integer>();

//         numbers.add(1);
//         numbers.add(2);
//         numbers.add(3);
//         numbers.add(4);
//         numbers.add(5);

        
//         System.out.println(numbers.toString());

//     numbers.forEach(number ->{
//      //   System.out.println(number * 2);

//      numbers.set(numbers.indexOf(number), number * 2);
//     });
        
//         System.out.println(numbers.toString());


//         numbers.remove(Integer.valueOf(3));

//         System.out.println(numbers.toString());
        
//         numbers.clear();
        
//         System.out.println(numbers.toString());
        
//     }
// }







// // import java.util.Arrays;

// // class tuts2 {
// //     public static void main(String[] args){
// //          char vowel[] = new char[5];

// //          vowel[0] = 'i';
// //          vowel[1] = 'o';
// //          vowel[2] = 'u';
// //          vowel[3] = 'e';
// //          vowel[4] = 'a';
  
// //       System.out.println(Arrays.toString(vowel));
// //       Arrays.sort(vowel);
// //       System.out.println(Arrays.toString(vowel));

// // //Array Tricks

// //       char key ='e';
// //       int foundIndex = Arrays.binarySearch(vowel, key);
// //       System.out.println(foundIndex);
      
// //       Arrays.fill(vowel,'x');
// //       System.out.println(Arrays.toString(vowel));
// //     }
    
// // }
