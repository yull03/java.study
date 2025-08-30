package day02;

public class Vereable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		p("Verieable Example");
		p("\033[1m" + "Verieable Example" + "\\033[0m");
		
		//1. int, long, float, double
		int var1 = 30; //정수를 정수에 넣음
		long var2 = 30; //정수를 정수보다 더 큰 곳에 넣음
		
		double var3 =3.1; //double을 double에 넣음
//		float var4 =3.1; //넓은 곳 에서 좁은 곳으로는 못감 
		float var4 =(float)3.1; 
		
		int var5 = (int)3.1;
		p("var ="+var5);
		
		double var6 = var5;
		p("var6="+var6);
		
		float var7=3.1F;
		long var8=3L;
		
		//2. char : 문자로 입력하더라도 숫자로 저장됨
		char ch1='a'; 
				// ASCII(American Standard Code for International Interchange)
		char ch2 = 97;
		char ch3 = 0x61; //16진수
		char ch4='A'; //0x41, 65
		p("ch1,ch2,ch3 : " + ch1+ch2+ch3);
		
		//3.String
		String myName = "kim yull";
		p("My name is" + "\" "+ myName+ "\"");
		
		
		//4.boolean : true or false
		boolean b1 = true;
		boolean b2 = 3 < 5;
		p("b1,b2 =" + b1+"," +b2);
	
	}
	public static void p(String str) {
		System.out.println(str);
	}
}
