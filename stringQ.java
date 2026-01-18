//palindrome is matlab a word  Same rha ga sida likha ya olta ex= madam;
// public class stringQ{
//     public static boolean  palindrome(String str) {
//         int n = str.length();
//         for (int i = 0; i < n/2; i++) {
//             if (str.charAt(i) != str.charAt(n-1-i)) {
//                return false ;
                
//             }
            
//         }
//         return true;
        
//     }
//     public static void main(String[] args) {
//         String str = "madam";
//        System.out.println(palindrome(str)); 
//     }
// }
// USE FOR STRING IS EQUALS OR NOT//
// public class stringQ{
//     public static void main(String[] args) {
//         String a1 = "sem";
//        // string a3 = "sem";
//         String a2 = new String("sem");
//         if (a1.equals(a2)) {System.out.println("sahui hab");
            
//         }
//         else{
//             System.out.println("galte ha ");

//         }
//     }

// }

//FORR SUB STRING//
// public class stringQ{
//     public static void main(String[] args) {
//         String a = "heloochoko";
//         System.out.println(a.substring(1,2));
//     }
// }
// public class stringQ{
//     public static void main(String[] args) {
//         String her[] = {"nanu","choko","sher"};
//         String largest = her[0];
//         for (int i = 0; i < her.length; i++) {
//             if (largest.compareTo(her[i])<0) {
//                 largest = her[i];
                
//             }
            
//         }
//         System.out.println(largest);
//     }
// }
// q: convert first letter of word ointo a uppercasee//
// public class stringQ{
//     public static String uppercase(String str){
//         StringBuilder sb = new StringBuilder("");
//         char ch = Character.toUpperCase(str.charAt(0));
//         sb.append(ch);
//         for (int i = 1; i < str.length(); i++) {
//             if (str.charAt(i)==' ' && i<str.length()-1) {
//                 sb.append(str.charAt(i));
//                 i++;
//                 sb.append(Character.toUpperCase(str.charAt(i)));
                
//             }
//             else{
//                 sb.append(str.charAt(i));
//             }
            
//         }
//         return sb.toString();


//     }
//     public static void main(String[] args) {
//         String str = "hellp sem ";
//         System.out.println(uppercase(str));
//     }
// }
public class stringQ{
    public static String compress(String str){
        String newstr = "";
        for (int i = 0; i < str.length(); i++) {

            Integer count = 1;
            while (i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) { 
                count++;
                i++;
                
            }
            newstr += str.charAt(i);
            if (count>1) {
                newstr += count.toString();
                
            }

        }
        return newstr;

    }
    public static void main(String[] args) {
        String str = "aaaavvvsssfs";
        System.out.println(compress(str));
    }
}
