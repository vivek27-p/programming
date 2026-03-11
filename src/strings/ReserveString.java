package strings;

public class ReserveString {

    public static void main(String[] args) {

        String s="hello";
        System.out.println("Original String "+s);
       StringBuilder reverse= new StringBuilder();
        for (int i=s.length()-1;i>=0;i--){
            reverse.append(s.charAt(i));
        }

        System.out.println("Reverse String "+reverse);
    }
}
