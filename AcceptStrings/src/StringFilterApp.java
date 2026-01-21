

	import java.io.BufferedWriter;
	import java.io.FileWriter;
	import java.io.IOException;
	import java.util.ArrayList;
	import java.util.List;
	import java.util.Scanner;
	import java.util.stream.Collectors;

	public class StringFilterApp {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        List<String> list1 = new ArrayList<>();
	        
	        System.out.println("Enter number of strings:");
	        int n = sc.nextInt();
	        
	        System.out.println("Enter Strings:");
	        for(int i = 0; i < n; i++) {
	            list1.add(sc.next());
	        }
	        
	        // Filter strings starting with 'A' using stream
	        List<String> list2 = list1.stream()
	                                  .filter(s -> s.startsWith("A"))
	                                  .collect(Collectors.toList());
	        
	        // Write list2 data to file
	        try(BufferedWriter bw = new BufferedWriter(new FileWriter("data.txt"))) {
	            for(String s : list2) {
	                bw.write(s);
	                bw.newLine();
	            }
	            System.out.println("Strings written to data.txt successfully!");
	        } catch(IOException e) {
	            System.out.println("Error writing file: " + e.getMessage());
	        }
	        
	        sc.close();
	    }
	}


