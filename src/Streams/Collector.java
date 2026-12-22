package Streams;
import java.util.*;
import java.util.stream.Collectors;
public class Collector {
public static void main(String[] args) {
	List<Integer> number=Arrays.asList(10,20,30,40,45);
	String result=number.stream()
			.filter(n->n >25)
			.map(String::valueOf)
			.collect(Collectors.joining(" "));
	System.out.println(result);
}
}
