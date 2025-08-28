package excel_poi;

public class GenerateAlphaNumericRandondata {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=20;
		
		String AlphaNumericString = "ABCDEF023456789abcdefghig";
		
		StringBuilder sb = new StringBuilder(n);
		
		for(int i=0;i<n;i++)
		{
			int index = (int)(AlphaNumericString.length()*Math.random());
			
			sb.append(AlphaNumericString.charAt(i));
		}

	}

}
