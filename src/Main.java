import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int nVotes = sc.nextInt();
		sc.nextLine(); // absorb the end of line character.
		String votes = sc.nextLine();
		
		int aCount = 0;
		int bCount = 0;
		
		for (int i=0;i<nVotes;i++) {
			char v = votes.charAt(i);
			if (v=='A') {
				aCount++;
			} else {
				bCount++;
			}
		}
		
		if (aCount>bCount) {
			System.out.print("A");
		} else if (aCount<bCount) {
			System.out.print("B");
		} else {
			System.out.print("Tie");
		}
		
	}

}
