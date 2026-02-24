package snippet;

public class Variable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int mynum = 36;

		String website = "sagar sable  class";

		System.out.println(mynum + "website");

		System.out.println(website);

		int[] arr = new int[6];

		// int[] arr = new int[6];

		arr[0] = 1;
		arr[1] = 2;
		arr[3] = 7;
		arr[4] = 9;
		arr[5] = 5;

		int[] arr2 = { 1, 2, 3, 4, 5, 68, 90 };

		System.out.println(arr[4]);

		for (int i = 0; i < arr2.length; i++) {
			System.out.println(arr2[i]);

			String[] name = { "sagar", "sabale", "class" };

			for (int i1 = 0; i1 < name.length; i1++) {
				System.out.println(name[i1]);
			}

			for (String s : name) {
				System.out.println(s);
			}

		}

	}
}
