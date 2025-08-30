package day05;

import java.util.Random;

import utils.Mu;

public class SwitchEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Mu.p("Switch Example");
		
		Random rd = new Random();
		
		int i = rd.nextInt(3); // i는 0, 1, 2 중 하나
		
		switch(i) {
			case 0:
				Mu.p("0 입니다 꽝 입니다.");
				break;
			case 1:
				Mu.p("1입니다 꽝 입니다.");
				break;
			case 2:
				Mu.p(Mu.RED + Mu.BOLD + "축하합니다 당첨입니다. " + Mu.END);
				break;
			default:
				Mu.p("엄청난 스템 버그 발생 ... 정상 아님");
			
		}
		
		// 의도적으로 break를 뺴는 경우
		//아래 단계 작업 상위 작업을 반드시 포함해야하는 경우 
		// 작업간 계층구조가 존재할 때
		
		int workProcess =rd.nextInt(4);
		Mu.p("앞으로해야 할 작업은???");
		
		switch(workProcess) {
			case 0:
				Mu.p("Step1 : 작업 준비 ");
			case 1:
				Mu.p("Step2 : 개발 준비 ");
			case 2:
				Mu.p("Step3 : 개발 완료 ");
			case 3:
				Mu.p("Step4 : 출시 준비 ");
		}
		
		//if 문으로 구현 한다면
		if(workProcess == 0) {
			Mu.p("Step1 : 작업 준비");
			Mu.p("Step2 : 개발 준비");
			Mu.p("Step3 : 개발 완료");
			Mu.p("Step4 : 출시 준비");
		}else if(workProcess == 1) {
			Mu.p("Step2 : 개발 준비");
			Mu.p("Step3 : 개발 완료");
			Mu.p("Step4 : 출시 준비");
		}else if(workProcess == 2) {

			Mu.p("Step3 : 개발 완료");
			Mu.p("Step4 : 출시 준비");
		}else {
			Mu.p("Step4 : 출시 준비");
		}
		
		// switch case 를 이용하여 다음을 구현해 보세요.
		//임의의 수(0~9)를 하나 얻는다.
		//홀수 인지 짝수인지 출력하는 로직을 구현해보세요.
		
		int num= rd.nextInt(10);
		
	switch(num  % 2) {
		case 0:
			Mu.p("num : " + num + "짝수");
			break;
		case 1:
			Mu.p("num : " +num + "홀수");
	}
	
	switch(num) {
 		case 0:
 		case 2:
 		case 4:
 		case 6:
 		case 8:
 			Mu.p("num : " + num + "짝수");
 			break;
 		case 1, 3, 5, 7, 9:
 			Mu.p("num : " +num + "홀수");

 			
 }
	
	
		
		

	}

}
