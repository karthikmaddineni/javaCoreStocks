import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamsIntro {
    public static void main(String[] args) {
        List<Integer> integerList = List.of(2,3,4,5,6,7,8,9,10,11,12);
        System.out.println("Ints list :"+integerList);
        //generate a list which holds the squares of integersList
        //iterate through the int's list and get sq's
        //intermediate function,  terminal function
        List<Integer> sq_collect = integerList.stream()
                .map(num -> num * num)
                .collect(Collectors.toList());
        System.out.println("Sq of Ints :"+sq_collect);
        List<Integer> even_collect = integerList.stream()
                .map(num -> num * num)
                .filter(num1 -> {
                        return num1 % 2 == 0;
                })
                .sorted(Comparator.comparing(Integer::intValue).reversed())
                .collect(Collectors.toList());
        System.out.println("evens in Sq :"+even_collect);

        String firstValue = "Karthik";
        String emptyString = null;
        Optional<String> firstOptional = Optional.of(firstValue);
        try {
            System.out.println(firstOptional.get());
        }catch (NullPointerException e){
            System.out.println("Null found");
        }
        firstOptional.ifPresent(System.out::println);
//        Optional<String> secondOptional = Optional.ofNullable(emptyString);
//        try {
//            System.out.println(secondOptional.get());
//        }catch (NullPointerException e){
//            throw new NullPointerException("Null found :" +e);
//        }

        Optional<Integer> reduce = integerList.stream().reduce((int1, int2) -> int1 + int2);
        reduce.ifPresent(num->System.out.println(reduce));
    }
}
