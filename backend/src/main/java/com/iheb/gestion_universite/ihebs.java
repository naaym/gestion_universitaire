package com.iheb.gestion_universite;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Supplier;

@FunctionalInterface
interface MyFunctionalInterface {
    String myMethod(String message);
}
@FunctionalInterface
interface teste<T,R> {
    R accept(T t);
}
public class ihebs {
    public static void main(String[] args) {
        MyFunctionalInterface test = new MyFunctionalInterface() {
            @Override
            public String  myMethod(String message) {
                return message ;
            }
        };
        System.out.println(test.myMethod("Hello world"));







        teste <String, String> test2 = s -> s;
        String str = "hello";
        Supplier<Integer> length = str::length;
        System.out.println(length.get());
        BiFunction<String, String, String> concat = String::concat;
        System.out.println(concat.apply("Hello," , "world!"));


        BiPredicate<Integer, Integer> isGreaterThan = (a, b) -> a > b;
	    System.out.println(isGreaterThan.test(5,2));


        Set<String> set = new HashSet<>();
        set.add("lksjdfi");
        System.out.println(set );
}
}
