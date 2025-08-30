package eurekaAccounts.functionalProgramming;

import java.math.BigDecimal;
import java.security.spec.RSAOtherPrimeInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.*;

public class FunctionalProgrammingExamples {
    public static void main(String[] args) {
        //===================================================================================
        //consumer takes an input and returns Void Consumer<T> return void
        Consumer<String> sampleConsumer = inputString -> System.out.println("The input given is : "+inputString);
        //to use the Consumer method we need to use the .accept
        sampleConsumer.accept("Karthik");
        System.out.println("sampleConsumer class name is: "+sampleConsumer.getClass());
        //========================================================================================
        Consumer<BigDecimal> sampleConsumer02 = bigDeci -> {
            int compareOutput = bigDeci.compareTo(BigDecimal.ZERO);
            System.out.println("Compared BigDeci is :"+compareOutput);
        };
        sampleConsumer02.accept(new BigDecimal(2));
        System.out.println("sampleConsumer02 class name is: "+sampleConsumer02.getClass());
        //======================================================================================
        //unary operator<T> returns T
        UnaryOperator<Integer> unaryOperator = inputNum -> {
          return inputNum*inputNum;
        };
        System.out.println("From UnaryOperator:::"+unaryOperator.apply(10));
        //============================================================================
        //BinaryOperator<T,T> returns T
        //BinaryOperator takes two inputs of same type and just return one type
        BinaryOperator<Integer> binaryOperator = (inputNum1,inputNum2)->{
            return inputNum1+inputNum2;
        };
        System.out.println("From BinaryOperator:::"+binaryOperator.apply(10,20));
        //=====================================================================================
        //supplier wont take any input just takes the return type, and returns
        //Supplier< > returns R;
        Supplier<String> sampleSupplier =() ->{
            return "Karthik";
        };
        Supplier<Double> sampleSupplier02 = ()->{
            return Math.random();
        };
        System.out.println("From the Supplier:::"+sampleSupplier.get());
        System.out.println("From the sampleSupplier02:::"+sampleSupplier02.get());
        //======================================================================================
        //Bi-consumer, takes two inputs of different types and return void;
        //biConsume<T,V> returns void;
        BiConsumer<String,Integer> sampleBiconsumer = (inputString,inputNumber)->{
            if(inputString.length() == inputNumber){
                System.out.println("From BiConsumer:::Length is greater");
            }else{
                System.out.println("From BiConsumer:::length is shorted");
            }
        };
        sampleBiconsumer.accept("Karthik",10);
        //============================================================================
        //predicate takes one input and return bool
        //predicate<T> return bool
        Predicate<Integer> samplePredicate = inputNumber01->{
          if(inputNumber01 % 2 == 0){
              return true;
          }else {
              return false;
          }
        };
        System.out.println("From Predicate:::If number Even : "+samplePredicate.test(10));
        //=============================================================================
        //bi-predicate takes two inputs and return bool
        //bi-predicate<T,V> return bool
        BiPredicate<String,Integer> sampleBipredicate = (inputSting01,inputNumber01)->inputSting01.length()>inputNumber01;
        System.out.println(sampleBipredicate.test("Karthik",10));
        //======================================================================
        //function<T,R> return R;
        Function<String,Integer> sampleFunction = c->c.length();
        Function<String,Integer> firstFunction = String::length;
        System.out.println("String length is :"+sampleFunction.apply("karthik"));
        System.out.println("String length is :"+firstFunction.apply("karthik"));
        //=============================================================================
        //Chaining functional interfaces, 2nd function, which takes the 2nd function
        Function<String,Integer> secondFunction = firstFunction.andThen(integer -> integer*integer);
        System.out.println("The output of Chained Fucntion : "+secondFunction.apply("Karthik"));
        //========================================================================
        //-> lambda function
        // :: method referencing
        //method referencing using consumer
        Consumer<String> consumer03 = System.out::println;
        consumer03.accept("1");
        consumer03.accept("2");
        //========================================================================
        //supplier using method referencing
        Supplier<Double> supplier03 = Math::random;
        supplier03.get();


        ArrayList<String> testList =  new ArrayList<>(
                Arrays.asList("MSFT","NVDA","ABC","TEST","UMC")
        );
        for(String s: testList){
            System.out.println(s);
        }
        testList.forEach(c -> {
            System.out.println(c);
        });

        testList.forEach(System.out::println);
    }
}
