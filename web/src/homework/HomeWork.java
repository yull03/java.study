package homework;

import java.util.Random;

import utils.Mu;

public class HomeWork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random rd = new Random();
		
//		//1) 주사위 기본
		//목표: 16 난수 출력
		//요구사항: 0~5 에서 뽑아 +1
		//예시: Random Dice: 3
		//힌트: rd.nextInt(6)은 05
		int BASE =1;
		int result = rd.nextInt(6) + BASE;
		Mu.p("Random Dice : " + result);
		
//		2) BASE 적용 주사위
//
//		목표: 임의의 BASE(예: 3)를 더해 4~9 범위 만들기
//		요구사항: int BASE=3; result = rd.nextInt(6)+BASE;
//		예시: Random Dice with BASE(3): 7
		
		int BASE1 = 3;
		int result1 = rd.nextInt(6)+ 1 + BASE1;
		Mu.p("Random Dice : " + result1);
		
//		3) 대문자 하나(A~Z)
//
//		목표: 랜덤 대문자 1개
//		요구사항: 65('A') + rd.nextInt(26) 후 (char) 캐스팅
//		예시: Random Char: Q
//		힌트: 아스키/유니코드 코드포인트 이용
		
		char rchar1=  (char)(rd.nextInt(26) + 65);
		Mu.p("Random char : " + rchar1 );
		
//		4) 소문자 하나(a~z)
//
//		목표: 랜덤 소문자 1개
//		요구사항: 97('a') + rd.nextInt(26)
//		예시: Random Char: g
		
		char rchar2= (char)(rd.nextInt(26)+97);
		Mu.p("Random char : " + rchar2 );
		
//		5) 대/소문자 중 하나
//
//		목표: AZ 또는 az 중 하나
//		요구사항: 65 + 32*rd.nextInt(2) 로 대/소문자 베이스 선택, 거기에 + rd.nextInt(26)
//		예시: Random Char: k 또는 J
//		힌트: 32는 대↔소 문자 코드 차이
		
		char rchar3 = (char)(rd.nextInt(26) + 65 + rd.nextInt(2)*32);
		Mu.p("Random char :  " + rchar3);
		
		// ==================== 문제 6 ====================
		// 랜덤 소문자 3개 이어 붙이기
		// 목표: a~z 중에서 랜덤 소문자 3개를 뽑아 문자열처럼 출력하기
		// 요구사항: char 변수를 세 번 만들어서 각각 랜덤 소문자 저장 후 출력하기
		// 예시 출력: Random lowercase word: ksd
		
		String smallcaseword ="";
		smallcaseword +=(char)(rd.nextInt(26)+97);
		smallcaseword +=(char)(rd.nextInt(26)+97);
		smallcaseword +=(char)(rd.nextInt(26)+97);
		
		Mu.p("랜덤한 소문자 3개 : " + smallcaseword);

		// ==================== 문제 7 ====================
		// 랜덤 대문자 2개 + 숫자 1개
		// 목표: 대문자 2개, 숫자 1개를 이어 붙여서 출력하기
		// 요구사항: 
		//   대문자: (char)(rd.nextInt(26) + 65)
		//   숫자: (char)(rd.nextInt(10) + 48)   // '0' = 48
		// 예시 출력: Random code: AB7
		
		String caseword="";
		caseword +=(char)(rd.nextInt(26)+65);
		caseword +=(char)(rd.nextInt(26)+65);
		caseword +=rd.nextInt(10);
		Mu.p("random length : " + caseword);
		
		//문자열를 만든다는 점에서 이 방법이 좀 더 정확한 개념
		String caseword2="";
		caseword2 +=(char)(rd.nextInt(26)+65);
		caseword2 +=(char)(rd.nextInt(26)+65);
		caseword2 +=(char)(rd.nextInt(10)+ 48);
		Mu.p("random length : " + caseword2);

		// ==================== 문제 8 ====================
		// 주사위 2개 합 구하기
		// 목표: 주사위 두 번 던져서 나온 수의 합 출력하기
		// 요구사항: 
		//   rd.nextInt(6) + 1 을 두 번 계산해서 더하기
		// 예시 출력: Dice1: 4, Dice2: 6, Sum: 10
		
		int result2=rd.nextInt(6)+BASE;
		int result3=rd.nextInt(6)+BASE;
		int sum = result2 + result3;
		
		Mu.p("Dice1: " + result2 + ", Dice2: " + result3 + ", Sum: " + sum );

		// ==================== 문제 9 ====================
		// 랜덤 대문자 하나와 소문자 하나
		// 목표: 무작위 대문자와 무작위 소문자를 하나씩 뽑아 붙여서 출력하기
		// 예시 출력: Random Char Pair: Gp
		
		String rdAlpha="";
		rdAlpha += (char)(rd.nextInt(26)+65);
		rdAlpha += (char)(rd.nextInt(26)+97);
		Mu.p(" pass : " + rdAlpha);

		// ==================== 문제 10 ====================
		// 랜덤 비밀번호 (간단 버전)
		// 목표: 대문자 하나 + 소문자 하나 + 숫자 하나 조합으로 3자리 비밀번호 만들기
		// 예시 출력: Simple Password: Kt5
		
		String rdPass="";
		rdPass +=(char)(rd.nextInt(26)+65);
		rdPass +=(char)(rd.nextInt(26)+97);
		rdPass +=(char)(rd.nextInt(10)+48);
		Mu.p(" Simple Password : " + rdPass );
	}

}
