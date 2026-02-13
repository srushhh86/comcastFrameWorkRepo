package frame4febmockpractice;

public class GenerateRandomAplhaNumeri {
	public static void main(String[] args) {
		int n=10;
		String alpa="ABCDEFGHIGKLMNOPQRSTUVWXYZ123456";
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<n;i++)
		{
			int index=(int)(alpa.length()*Math.random());
		
			sb.append(alpa.charAt(index));
			
		}
		System.out.println(sb);
		
	}

}
