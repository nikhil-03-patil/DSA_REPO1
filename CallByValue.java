public class CallByValue {
    public static void ChangeNum(int num){
        System.out.println("value before changing:" + num);
        num = 20;
        System.out.println("value after changing:" + num);
    }
    public static void main(String[] args) {
        int ogNum = 10;
        System.out.println("original value before method call:"+ ogNum);
        ChangeNum(ogNum);
        System.out.println("value after method call: "+ ogNum);
    }
}

/*
 When originalNum (value 10) is passed to ChangeNum(), a copy of 10 is made and assigned to the parameter num. 
 Inside the method, num is changed to 20. 
 This change only affects the num variable within ChangeNum(). The originalNum in main remains untouched.
 */