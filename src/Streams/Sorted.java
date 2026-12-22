package Streams;
import java.util.*;
public class Sorted {
public static void main(String[] args) {
	List<Integer> number=Arrays.asList(0,1,7,5,6,4,5,3,8);
	number.stream()
	.sorted()
	.forEach(System.out::println);
System.out.println("\n");
number.stream().sorted(Comparator.reverseOrder())
.forEach(System.out::println);
}
}
