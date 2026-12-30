package dailyAssignment;

public class DailyAssignmnet_factorailOf7 {

	public static void main(String[] args) {
		
		int num = 7;
        int factorial = 1;
        int count = 1;

        while (count <= num) {
            factorial = factorial * count;
            if(count<num)
            
            	System.out.print(count+ "* ");
            
            else
            
            	System.out.print(count);
            	 count++;
        }

        System.out.print("=" + factorial);
    }
		// TODO Auto-generated method stub

	

}
