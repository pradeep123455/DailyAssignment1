package dailyAssignment;

public class DailyPrograme_gcd {

	public static void main(String[] args) {
		int num1=12;
		int num2=18;
		int gcd=1;
		int count=1;
		while(count<num2)
		{
			if(num1%count==0 && num2%count==0)
			gcd=count;
			count++;
			}
	System.out.println(gcd);
	}

}
