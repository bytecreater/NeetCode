public class Permutation_of_ABC {
    public static void printPermutation(String str , int l, int r){
        if(l == r){
            System.out.println(str);
            return;
        }

        for(int i = l; i <= r; i++){
            str = swap(str,l,i);
            printPermutation(str, l+1, r);
            str = swap(str,l,i);
        }
    }

    public static String swap(String str, int i, int j) {
        char[] charArray = str.toCharArray();
        char temp = charArray[i];
        charArray[i] = charArray[j];
        charArray[j] = temp;
        return String.valueOf(charArray);
    }

    public static void main(String[] args) {
        String str = "ABC";
        printPermutation(str, 0, str.length() - 1);
    }
}
