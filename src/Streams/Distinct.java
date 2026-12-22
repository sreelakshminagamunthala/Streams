package Streams;
import java.util.*;
public class Distinct {
public static void main(String[] args) {
	List<Integer>number=Arrays.asList(10,20,30,20,40);
	number.stream()
	.distinct()
	.forEach(System.out::println);
}
}
