package D;

import java.util.HashSet;
import java.util.Set;

public class ArrayDuplicateExists {

	public static void main(String[] args) {

		int num[] = {12, 34, 56, 23, 1, 2, 67, 89, 56, 45, 4, 34, 20};

		Set<Integer> set = new HashSet<>();

		for (int a : num) {

			if (!set.add(a)) {
				System.out.println("Duplicate exists");
				break;
			}
		}

	}
}
