package Streams;
import java.util.function.Consumer;
public class Static {
static void display(String name) {
	System.out.println(name);
}
public static void main(String[] args) {
	Consumer<String> c=Static:: display;
	c.accept("java");
} 
}
