public class matrix{
    
public static void main(String[] args) {
   int[][] mta = {{1,2,3},{4,5,6}};
   int[][] mtb = {{1,2},{3,4},{5,6}};

   int r1 = 0,r2 = 0,r3 = 0,r4 = 0;
   
   for (int i = 0; i < mta.length; i++){
    for(int e = 0; e < mtb.length; e++){
        if (i == 0){
            r1 += mta[i][e] * mtb[e][i];
            r2 += mta[i][e] * mtb[e][i + 1];
        }
        else{
            r3 += mta[i][e] * mtb[e][i - 1];
            r4 += mta[i][e] * mtb[e][i];
        }

    }
   }

   int[][] result = {{r1,r2},{r3,r4}};
   System.out.println(result.toString());

    }
    
}
