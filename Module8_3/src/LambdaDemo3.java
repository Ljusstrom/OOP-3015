interface Addable<T> {
    T add(T a, T b);
}

public class LambdaDemo3 {
    public static void main(String[] args) {
        // Lambda expression without return keyword.  
        Addable<Integer> ad1 = (a,b)->(a+b);
        System.out.println(ad1.add(10,20));

        // Lambda expression with return keyword.    
        Addable<Integer> ad2 = (Integer a,Integer b) -> {
            return (a+b);
        };
        System.out.println(ad2.add(100,200));
    }
}  