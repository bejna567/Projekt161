package h2;

public class H2_main {
	
	
	private static final int CACHE_SIZE = 1000;
	private static long[] cache = new long[CACHE_SIZE];
	
	public static void main(String[] args) {
		benchmark(40);	
	}
	
	public static void benchmark(int n) {
		
		
	}

	public static long fibonacci(int n) {
		
		
		
		return -1;
	}
	
	public static long fibonacciCached(int n) {
		
		
		
		
		
		return -1;
	}
	
	public static long fibonacciIterative(int n) {
		
		
		return -1;
	}
	
	private static void clearCache() {
		for (int i = 0; i < cache.length; i++) cache[i] = 0;
	}

}
