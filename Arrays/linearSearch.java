import java.util.*;
public class linearSearch {
    public static int ls(String menu[], String key){
        for(int i=0; i<menu.length;i++){
            if(menu[i]==key){
                return i;  // returns the index of the key
            }
        }
        return -1; // key not found
    }

    public static void main(String[] args) {
        //int numbers[] = {2,4,6,8,10,12,14,16};
        //int key = 12;
        String menu[] = {"dosa","idli","medu vada","samosa","vadapav","coke"};
        String key = "vadapav";
        int index = ls(menu, key);
        //int index = ls(numbers, key);
        if(index == -1){
            System.out.println("KEY NOT FOUND");
        }else{
            System.out.println("key item "+key+" is at index: " + index);
        }
    }
}
