package day05;

import java.util.Random;

import utils.Mu;

public class ifEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
		Random rd = new Random();
		
		int a = rd.nextInt(151);
		Mu.p("현재 뽑힌 a 의 값 : " + a);
		
		if(a > 100) {
			Mu.p(Mu.RED + "a는 매우  큰 수 입니다." + Mu.END);
		}else if(a > 50) {
			Mu.p(Mu.GREEN + "a는 적당히 큽니다. " + Mu.END);
		}else {
			Mu.p("a는 너무 작은 수 입니다.");
		}
		
		//nested
		int eng = rd.nextInt(101);
		int math = rd.nextInt(101);
		Mu.p("영어 : " + eng + ", " + "수학 : " + math);
		
		//영어와 수학 점수가 모두 60점 이상이면 Pass, 아니면 Fail을 출력하시오.
		// 영어 : **점, 수학 : ** 점, Pass or Fail
		
		if(eng >= 60 && math >= 60) {
			Mu.p(Mu.GREEN+"Pass" + Mu.END);
		}else{
			Mu.p(Mu.RED+"Fail"+Mu.END);
		}
	}
	

}
