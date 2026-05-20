import java.util.ArrayList;

<<<<<<< HEAD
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
=======

public class BinarySearch {


public static int rank( ArrayList<Song> data , String key ) {
 int lo = 0;
 int hi = data . size ();
 while ( lo < hi ) {
int mid = lo + ( hi - lo ) / 2;
if ( data.get(mid).getArtist().compareTo( key ) < 0) {
 lo = mid + 1;
 } else {
hi = mid ;
>>>>>>> bbfe695 (Primera subida de mis archivos de Java)
 }
 }
 return lo ;
 }
}
