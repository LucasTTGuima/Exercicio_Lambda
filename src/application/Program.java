package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;

import entities.Product;
import services.ProductService;

public class Program {

	void main() {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		IO.print("Enter full file path: ");
		String path = sc.nextLine();
		IO.print("Enter salary: ");
		Double baseSalary = sc.nextDouble();
		
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			
			List<Product> list = new ArrayList<>();
			String line = br.readLine();
			
			while(line != null) {
				String[] fields = line.split(",");
				list.add(new Product(fields[0], fields[1], Double.parseDouble(fields[2])));
				line = br.readLine();
			}
			
			Comparator<String> comp = (s1,s2) -> s1.toUpperCase().compareTo(s2.toUpperCase());
			
			List<String> emails = list.stream()
					.filter(p -> p.getSalary() > baseSalary)
					.map(p-> p.getEmail())
					.sorted(comp)
					.collect(Collectors.toList());
			
			ProductService ps = new ProductService();
			double sum = ps.filteredSum(list, p-> p.getName().charAt(0) == 'A');
			
			IO.println("Email of people whose salary is more than " + String.format("%.2f", baseSalary) + ": ");
			emails.forEach(IO :: println);
			
			IO.println("Sum of salary of people whose name starts with 'M': " + String.format("%.2f", sum));
			
		} catch (IOException e) {
			IO.println("Error: " + e.getMessage());
		}
		
		sc.close();
	}
}
