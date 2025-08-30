package day11;

import utils.Mu;

public class StringTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1. length()
		String str1 = "12784t9124612946146284204612486";
		String str2 = "한글은 몇자로 치심?";  // 한글도 1자로 인식함
		Mu.p("[length()] eng : " + str1.length());
		Mu.p("[length()] kor : " + str2.length());
		
		// 2. charAt()
		String str3 = "이것도 한글이 궁금합니다.";
		Mu.p("[charAt()] : " + str3.charAt(5));
		
		// 3. equals, equalsIgnoreCase
		String str4 = new String("abc");
		String str5 = new String("abc");
		Mu.p("[equals()] str4 == str5 : " + (str4==str5));
		Mu.p("[equals()] str4.equals(str5) : " + str4.equals(str5));
		String str6 = new String("AbC");
		Mu.p("[equals()] str4.equals(str6) : " + str4.equals(str6));
		Mu.p("[equals()] str4.equalsIgnoreCase(str6) : " + str4.equalsIgnoreCase(str6));
		
		// 4. replace()
		String str7 = "Heaven helps those who help themselves";
		String str8 = "help";
		Mu.p("[replace()] : " + str7.replace(str8, "____"));
		
		// 5. substring()
		String str9 = str7.substring(0, 4);
		Mu.p("[substring()] : " + str9);
		// 두 번째 인자를 생략할 경우
		String str10 = str7.substring(5);
		Mu.p("[substring()] : " + str10);
		
		// 실습문제 : str11에 str7의 오른쪽 다섯 글자를 넣으시오.
		String str11 = str7.substring(str7.length()-5);
		Mu.p("[substring()] : " + str11);
		
		// 6. trim()
		Mu.p("[trim()] : " + "       sky    ".trim());
		
		// 7. split()
		String[] str12 = str7.split(" helps ");
		for(String s : str12) {
			Mu.p("[split()] " + s);
		}
		
		// 단어별
		String str13 = "Minneapolis shooting live updates: 2 children killed, 17 injured after shooter opened fire during church school Mass";
		String[] result = str13.replace(":", "")
		                       .replace(",", "")
		                       .split(" ");
		for(String res : result) {
			Mu.p("[split()] 단어별 : " + res);
		}
		
		// 글자별
		String[] result2 = str13.split("");
		for(String res : result2) {
			Mu.p("[split()] 글자별 : " + res);
		}
		
		// 구분자가 여러 개일 때는 어떻게??  e 또는 space
		String[] result3 = str7.split("[e ]");
		for(String res : result3) {
			Mu.p("[split()] 여러글자별 : " + res);
		}
		
		// 8. matches(regular expression)
		String fileName = "data.zip";
		String checkRule = "(.*?)\\.(exe|sh|zip|alz)$";
		boolean checkResult = fileName.matches(checkRule);
		Mu.p("[matches()] : " + (checkResult? "너 뭐올리는거냐" : "업로드가능"));
		
		String phoneNum = "011-323-3311";
		String phoneCheckRule = "[0]{1}[1]{1}[0-1]{1}[-]{1}[0-9]{3,4}[-]{1}[0-9]{4}";
		checkResult = phoneNum.matches(phoneCheckRule);
		Mu.p("[matches()] : " + (checkResult? "전화번호타입입니다" : "이게뭐야"));
	}

}
