package Streams;
import java.util.*;
public class MapUpper {
public static void main(String[] args) {
	List<String> names=Arrays.asList("Java","Python","Spring");
	names.stream()
	.map(String::toUpperCase)
	.forEach(System.out::println);
}
}
