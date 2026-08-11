import java.util.Scanner;

public class _03_Insert_Num {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter Size of Array: ");
        int n = Sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter Elements of the Array: ");
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element at index " + i + ": ");
            arr[i] = Sc.nextInt();
        }
        System.out.print("Enter The Number To Be Inserted: ");
        int num = Sc.nextInt();
        System.out.print("Enter the Position (0-based index) at which number has to be added: ");
        int pos = Sc.nextInt();

        int newArr[] = new int[n + 1];  // Yahaan ek n+1 size ka naya array banaya gaya hai kyunki purane array arr[] ka size n tha
                                        //, lekin hume ek aur element insert karna hai, isliye size 1 bada kar diya.
  
        for (int i = 0; i < pos; i++) {  // Is loop mein hum 0 se pos-1 tak ke elements purane array se nikal kar naye array newArr[] mein 
                                         //copy kar rahe hain. Matlab pos tak ke saare elements same reh gaye, insert abhi tak nahi hua.
            newArr[i] = arr[i];
        }
       
        newArr[pos] = num; // Yahaan par jo number insert karna tha (num), usse directly pos wale index par rakh diya.
                           //Yahaan hi insertion hua.
     
        for (int i = pos; i < n; i++) {  // Ab jo bache hue elements the (pos se lekar n-1 tak), unhe humne naye array ke ek index aage
                                         // shift karke daal diya. Kyuki pos par ab naya number aa gaya hai, purane elements ko ek jagah
                                         // shift karna zaroori hai.
            newArr[i + 1] = arr[i];
        }
        System.out.println("Array after insertion of " + num + " : ");
        for (int j = 0; j < newArr.length; j++) {
            System.out.print(newArr[j] + " ");
        }
        Sc.close();
    }
}
