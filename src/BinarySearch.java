import java.util.ArrayList;

public class BinarySearch {


    public static <Song extends Comparable <? super Song > > int rank ( ArrayList<Song> data , ArrayList<Song> key ) {
 int lo = 0;
 int hi = data . size() ;
 while ( lo < hi ) {
 int mid = lo + ( hi - lo ) / 2;
 if ( data [ mid ]. compareTo ( key ) < 0) {
 lo = mid + 1;
 } else {
 hi = mid ;
 }
 }
 return lo ;
 }
}
