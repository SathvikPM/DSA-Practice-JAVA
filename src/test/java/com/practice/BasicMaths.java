package com.practice;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class BasicMaths {

    static final Scanner scan=new Scanner(System.in);

    public static void main(String[] args) {
//        countDigits();
//        countDigitsWhichDividesNum( 7);
//        reverse(1534236469);
//        isPalindrome(-121);
//        isEven(2);
//        getTable(9);
//        findSum(10);
//        oppositeFaceOfDice(6);
//        closestNumber(13,4);
//        nthTermOfAP(1,2,3);
//        gcd(10,20);
//        armstrongNumber(153);
//        findCubesSum();
//        tableSum();
//        windowSum();
//        fiboSum();
//          majorityElement();
//        divisableBy9();
//        bubbleSort();
//        missingNumber();
    }

    private static void findCubesSum() {
        Scanner scanner=new Scanner(System.in);
        int m=scanner.nextInt();
        int n=scanner.nextInt();
        int sum=0;
        for(int i=m;i<=n;i++){
            int cube=i*i*i;
            sum=sum+cube;
        }
        System.out.print(sum);

    }
    static void tableSum(){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            int product=n*i;
            sum=sum+product;
        }
        System.out.println(sum);
    }

    static void windowSum(){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=scan.nextInt();
        }
        int k=scan.nextInt();

        for(int i=0;i<=arr.length-k;i++){
            int max=arr[i];
            for(int j=i;j<k+i;j++){
                if(arr[j]>max){
                   max=arr[j];
                }
            }
            System.out.print(max+" ");
        }
    }

    static  void fiboSum(){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        int sum=0;
        for(int i=0;i<n;i++){
            int fibo=fibo(i);
            sum=sum+fibo;
        }
        System.out.println(sum);
    }
    static int fibo(int n){
        if(n<=1){
            return  n;
        }
        return fibo(n-1)+fibo(n-2);
    }
    public static void divisableBy9(){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        if(n%9==0){
            System.out.println("Number "+ n + " is divisable by 9");
        }else{
            System.out.println("Number "+ n + " is not divisable by 9");
        }
    }

    static void bubbleSort(){
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=scan.nextInt();
        }
        final_Array(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    static void final_Array(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]=temp;
                }
            }
        }
    }

    static void missingNumber(){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=scan.nextInt();
        }
        int totalSum=(arr.length+1)*((arr.length+1)+1)/2;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.print(totalSum-sum);

    }

    static void nearNumber(){
        
    }




    /*
    Given an integer num, return the number of digits in num that divide num.
    An integer val divides nums if nums % val == 0.

    Input: num = 7
    Output: 1
    Explanation: 7 divides itself, hence the answer is 1.
     */
    public static int countDigitsWhichDividesNum(int num) {
        int count=0;
        int originalNumber=num;
        while(num!=0){
            int last=num%10;
            if(originalNumber%last==0){
                count++;

            }
            num=num/10;
        }
        return count;

    }
    /*
    You are given an integer n.
    You need to return the number of digits in the number.
     */
    public static void countDigits(){
        int n=scan.nextInt();
        int count=0;
        while(n!=0){
            n=n/10;
            count++;
        }
        System.out.print(count);
    }

    /*
    Given a signed 32-bit integer x, return x with its digits reversed.
     If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.
     */
    public static int reverse(int x) {

        int rev=0;
        int last;
        while(x!=0){
            last=x%10;
            if (!(rev >= Integer.MIN_VALUE/10 && rev <= Integer.MAX_VALUE/10)) {
                return 0;
            }
            rev=rev*10+last;
            x=x/10;
        }
        return rev;


    }
   //Given an integer x, return true if x is a palindrome, and false otherwise.
    public static boolean  isPalindrome(int x) {
        int temp=x;
        int last=0;
        int rev=0;
        while(x>0){
            last=x%10;
            rev=rev*10+last;
            x=x/10;
        }
        if(rev==temp){
            return true;
        }else{
            return false;
        }

    }
    /*
    Given a positive integer n, determine whether it is odd or even.
    Return true if the number is even and false if the number is odd.
     */
    static boolean isEven(int n) {
        // code here
        if(n%2==0){
            return true;
        }
        return false;
    }
    /*
    Create the multiplication table from 1 to 10 for a given number n
     and return the table as an array.
     */
    static ArrayList<Integer> getTable(int n) {
        // code here
        ArrayList<Integer> list=new ArrayList<>(10);
        for(int i=1;i<=10;i++){
            list.add(n*i);
        }
        return list;

    }
    public static int findSum(int n) {
        // code here
        int sum=n*(n+1)/2;

        return sum;
    }
    /*
    Given an integer n. The task is to
    calculate the sum of the squares of the first  n natural numbers
     */

    public int sumOfSquares(int number) {
        // code here
        int sum=0;
        // for(int i=1;i<=number;i++){
        //     sum=sum+(i*i);
        // }

        //optimise solution
        sum=number*(number+1)*(2*number+1)/6;
        return sum;


    }

    /*
   You are given two numbers a and b.
    Your task is to swap the given two numbers.(With temp)
    */
    static List<Integer> swap(int a, int b) {
        // code here
        ArrayList<Integer> result=new ArrayList<>();
        int temp=a;
        a=b;
        b=temp;
        result.add(a);
        result.add(b);
        return result;
    }

    /*
   You are given two numbers a and b.
    Your task is to swap the given two numbers.(With out using temp)
    */
    static List<Integer> swap2(int a, int b) {
        // code here
        ArrayList<Integer> result=new ArrayList<>();

        a=a+b;
        b=a-b;
        a=a-b;
        result.add(a);
        result.add(b);
        return result;
    }
    /*
    Input: n = 6
    Output: 1
    Explanation: For dice facing number 6 opposite face will have the number 1.
     */
    static int oppositeFaceOfDice(int n) {
        // code here
        return 7-n;
    }

    /*
            Input: n = 13, m = 4
        Output: 12
        Explanation: 12 is the closest to 13, divisible by 4.

        Input: n = -15, m = 6
        Output: -18
        Explanation: Both -12 and -18 are closest to -15, but -18 has the maximum absolute value.
     */
    static int closestNumber(int n, int m) {
        // code here
        int leftCount=0;
        int leftResult=0;
        for(int i=n;Integer.MIN_VALUE<=i;i-- ){
            if(i%m==0){
                leftResult=i;
                break;
            }
            leftCount++;
        }
        int rightCount=0;
        int rightResult=0;
        for(int i=n;i<=Integer.MAX_VALUE;i++){
            if(i%m==0){
                rightResult=i;
                break;
            }
            rightCount++;
        }
        if(leftCount==rightCount){
            return (Math.abs(leftResult) > Math.abs(rightResult)) ? leftResult : rightResult;
        }
        if(leftCount<rightCount){
            return leftResult;
        }
        return rightResult;
    }
    /*
    Input: a1 = 2, a2 = 3, n = 4
    Output: 5
    Explanation: The series is: 2,3,4,5,6.... Thus, the 4th term is 5.
     */
    public static int nthTermOfAP(int a1, int a2, int n) {
        // code here
        int dif=a2-a1;
        int res=a1;
        for(int i=1;i<n;i++){
            res=res+dif;
        }
        return res;



    }
    //optimised
    public static int nthTermOfAPopt(int a1, int a2, int n) {
        int d = a2 - a1;          // common difference
        return a1 + (n - 1) * d;  // formula
    }

    /*
    Given two positive integers x and y, determine if y is a power of x.
     If y is a power of x, return True. Otherwise, return False.

    Examples:

    Input: x = 2, y = 8
    Output: True
    Explanation: 23 is equal to 8.
     */

    public boolean isPowerOfAnother(int X, int Y) {
        // code here
        int res=1;
        if(Y==1){
            return true;
        }
        for(int i=0;i<=Y;i++){
            res=res*X;

            if(res==Y){
                return true;
            }
        }
        return false;
    }


 /*
 Given a positive number n. Find the sum of all the digits of n.

    Examples:

    Input: n = 687
    Output: 21
    Explanation: Sum of 687's digits: 6 + 8 + 7 = 21
  */
    static int sumOfDigits(int n) {
        // code here
        int sum=0;
        int last=0;
        while(n>0){
            last=n%10;
            sum=sum+last;
            n=n/10;
        }
        return sum;
    }
   /*
   You are given an integer n. Your task is to reverse the digits, ensuring that the reversed number has no leading zeroes.
    Examples:
    Input: n = 122
    Output: 221
    Explanation: By reversing the digits of number, number will change into 221.
    */
    public int reverseDigits(int n) {
        // Code here
        int last=0;
        int res=0;
        while(n!=0){
            last=n%10;
            res=res*10+last;
            n=n/10;
        }
        return res;
    }

    /*
    Given two positive integers a and b, find GCD of a and b.
    Note: Don't use the inbuilt gcd function

    Examples:

    Input: a = 20, b = 28
    Output: 4
    Explanation: GCD of 20 and 28 is 4
     */

    public static int gcd(int a, int b) {
        // code here

        // int min=a<b?a:b;
        // int max=1;
        // for(int i=2;i<=min;i++){
        //     if(a%i==0 && b%i==0){
        //       max=i;
        //     }
        // }
        // return max;

        //optimise(eculean Algorithm)
        while(a>0 && b>0){
            if(a>b){
                a=a%b;
            }else{
                b=b%a;
            }
        }
        if(a==0){
            return b;
        }
        return a;
    }

   /*
    you are given a 3-digit number n, Find whether it is an Armstrong number or not.

    An Armstrong number of three digits is a number such that the sum of the cubes of its
    digits is equal to the number itself. 371 is an Armstrong number since 33 + 73 + 13 = 371.

    */
    static boolean armstrongNumber(int n) {
        // code here
        int temp=n;
        int last=0;
        int sum=0;
        int digits=countDigits(n);
        while(n!=0){
            last=n%10;
            sum=sum+power(digits,last);
            n=n/10;
        }
        if(sum==temp){
            return true;
        }
        return false;

    }
    static int countDigits(int n){
        int count=0;
        while(n!=0){
            n=n/10;
            count++;
        }
        return count;
    }
    static int power(int digits, int last){
        int res=1;
        for(int i=1;i<=digits;i++){
            res=res*last;
        }
        return res;
    }
    /*
    Aramstrong without inbuilt function
     */

    static boolean armstrongNumber2(int n) {
        int temp = n;
        int sum = 0;
        int digits = (int) Math.log10(n) + 1; // directly find digits without loop

        while (n > 0) {
            int last = n % 10;
            sum += Math.pow(last, digits); // use inbuilt power method
            n /= 10;
        }

        return sum == temp;
    }
        /*
        Given a number n, determine whether it is a prime number or not.
        Note: A prime number is a number greater than 1 that has
        no positive divisors other than 1 and itself(OPTIMISED)
         */
    static boolean isPrime(int n) {
        // code here
        if(n<2){
            return false;
        }
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    /*You are given an integer n.
    Form a new integer x by concatenating all the non-zero digits of n in their original order. If there are no non-zero digits, x = 0.
    Let sum be the sum of digits in x.
    Return an integer representing the value of x * sum.
    Input: n = 10203004
    Output: 12340
    Explanation:
    The non-zero digits are 1, 2, 3, and 4. Thus, x = 1234.
    The sum of digits is sum = 1 + 2 + 3 + 4 = 10.
    Therefore, the answer is x * sum = 1234 * 10 = 12340*/
    public long sumAndMultiply(int n) {
        int x=0;
        while(n>0){
            int last=n%10;
            if(last!=0){
                x=x*10+last;
            }
            n=n/10;
        }
        int x1=reverseNum(x);
        int sum=sumOfDigitss(x1);
        return (long)sum*x1;


    }
    public static int reverseNum(int x){
        int rev=0;
        while(x!=0){
            int last=x%10;
            rev=rev*10+last;
            x=x/10;
        }
        return rev;
    }
    public static int sumOfDigitss(int x){
        int sum=0;
        while(x!=0){
            int last=x%10;
            sum=sum+last;
            x=x/10;
        }
        return sum;
    }

    /*to Print Alternative Prime Numbers
    ex :2 5 11 17 23 31 41 47 */
    public static void PrintAlernativePrime()
    {

        int n=50;
        int count=1;

        for(int i=1;i<=50;i++){
            if(isPrimeforAlternative(i)){

                if(count%2!=0){
                    System.out.println(i);
                }
                count++;
            }
        }
    }
    public static boolean isPrimeforAlternative(int n){
        if(n<2){
            return false;
        }
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;

    }

    /*202. Happy Number
    Write an algorithm to determine if a number n is happy.
    A happy number is a number defined by the following process:
    Starting with any positive integer, replace the number by the sum of the squares of its digits.
    Repeat the process until the number equals 1 (where it will stay), or it loops endlessly in a cycle which does not include 1.
    Those numbers for which this process ends in 1 are happy.
    Return true if n is a happy number, and false if not.
            Example 1:
    Input: n = 19
    Output: true
    Explanation:
            12 + 92 = 82
            82 + 22 = 68
            62 + 82 = 100
            12 + 02 + 02 = 1*/
    public boolean isHappy(int n) { //better and prefreed for interviews
        HashSet<Integer> set=new HashSet<Integer>();
        int sum=calculateSum(n);
        while(sum!=1){
            if(set.contains(sum)){
                return false;
            }
            set.add(sum);
            sum=calculateSum(sum);
        }
        return true;
    }

    public static int calculateSum(int n){
        int sum=0;
        while(n!=0){
            int last=n%10;
            int sq=last*last;
            sum=sum+sq;
            n=n/10;
        }
        return sum;
    }

//    optimised
    public boolean isHappy2(int n) {
        if(n==1){
            return true;
        }
        if(n==4){
            return false;
        }
        int sum=0;
        while(n!=1){
            int last=n%10;
            int sq=last*last;
            n=n/10;
            sum=sum+sq;
        }
        return isHappy2(sum);

    }













}
