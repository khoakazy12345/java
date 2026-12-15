/**
 * CountdownRunner
 * infinite issue: remaining ++ 
 * syntax issues:
 *  1. missing ; on first print line
 *  2. missing ; on second print line
 *  3. There is no other issue?
 */

public class CountdownRunner {     
  public static void main(String[] args) {         
    int remaining = 5;          
    while (remaining > 0) {             
      System.out.println("Remaining: " + remaining);             
      remaining--;         
    }          
    System.out.println("Done!");     
  } 
}