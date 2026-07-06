package demo;

import java.util.ArrayDeque;

public class Q {
    public static void main(String[] Arg){
        ArrayDeque<Integer> ad=new ArrayDeque<>();
        ad.offerFirst(32);
        ad.offer(1);
        ad.offerFirst(21);
        System.out.println(ad.getFirst());
        System.out.println(ad.getLast());
        System.out.println(ad.removeLast());
        System.out.println(ad);
    }
}
