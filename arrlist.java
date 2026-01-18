import java.util.ArrayList;


public class arrlist{
    public static void swap( ArrayList<Integer> list, int idx1, int idx2){
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2,temp);


    }

    // public static void main(String[] args) {
    //     ArrayList<Integer> list = new ArrayList<>();
    //     list.add(1);
    //     list.add(2);
    //     list.add(9);
    //     list.add(4);
    //     list.add(5);
        
        // // Print the list
        // System.out.println("ArrayList: " + list);
        
        // // Print each element
        // for (int i = 0; i < list.size(); i++) {
   
        //     System.out.println("Element at index " + i + ": " + list.get(i));

        // to find a max value in this list //
        // int max = Integer.MIN_VALUE;
        // for (int i = 0; i < list.size(); i++) {
        //     if (max <list.get(i)) {
        //         max = list.get(i);
                
        //     }

            
        // }
        // System.out.println("max element = "+ max);
        //for swap//
// int idx1 = 1, idx2=2;
// System.err.println(list);
// swap(list, idx1, idx2);
// System.err.println(list);
// System.err.println(list);
// Collections.sort(list);// ascending order
// System.out.println(list);

// Collections.sort(list, Collections.reverseOrder());
// System.err.println(list);

// for 2d arr//

// public static void main(String[] args) {
//     ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
//     ArrayList<Integer> list = new  ArrayList<>();
//     list.add(1); list.add(2);
//     mainList.add(list);

//     ArrayList<Integer> list2 = new ArrayList<>();
//     list2.add(3); list2.add(4);
//     mainList.add(list2);

//     for (int i = 0; i < mainList.size(); i++) {
//         ArrayList<Integer> currList = mainList.get(i);
//         for (int j = 0; j < currList.size(); j++) {

//             System.err.print(currList.get(j));
//         }      
//         System.err.println(" ");  
//     }



// }}
//Container with max water//
public static int water( ArrayList<Integer> height)
{
    int maxwater = 0 ;

    //brute forse
    for (int i = 0; i < height.size(); i++) {
        for (int j = 0; j < height.size(); j++) {
            int ht = Math.max(height.get(i), height.get(j));
            int width = j-1;
            int currwater = ht*width;
            maxwater = Math.max (maxwater, currwater);
            
        }
        
    }
    return maxwater;

}
 public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(2);
        height.add(9);
        height.add(4);
        height.add(8);
        height.add(9);
        height.add(6);
        height.add(7);
        System.err.println(water(height));
    }}