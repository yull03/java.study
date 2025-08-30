package day08;

import java.util.Random;

import utils.Mu;

public class ArrayTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//열 개의이름, 열 개의 임의의 점수 (소수점 1자리)
		//점수 중 최고점과 최저점을 찾은 후 
		//그에 해당하는 이름과 점수를 출력
		
		//1.10개의 이름 설정하기
		String[] names= {"가","나","다","라","마","바","사","아","자","차"};
		//2. 10개의 임의의 점수(소수점 1자리) 생성하기 -float[] scores
		Random rd =new Random();
		float[] scores =new float[10];
		
		//(1) 0~1 사이의 소수를 뽑은 후 만드는 방법
		float score1=rd.nextFloat();
		Mu.p(""+score1);
		score1=score1 * 1000; // score1: 0~1000 사이의 소수
		score1 =(int)score1; // score1: 0~ 1000 사이의 정
		score1= score1/10;
		Mu.p(""+score1);
		
		//(2) 0~ 1000 사이의 정수를 뽑은 후 만드는 방법
		float score2 =rd.nextInt(1001)/10F;
		
			for(int i=0; i<scores.length; i++) {
			scores[i] =rd.nextInt(1001)/10F;
			}
			for(float score : scores)
				Mu.p("Score : " + score);
		
		//3. 최고점과 최저검, 최고점의 인덱스, 처저점의 인덱스 변수 생성
				int indexTop=0, indexBottom=0;
				float scoreTop=0, scoreBottom=100;
		
		//4. 최고점과 최저점 찾기(핵심)
			for(int i=0; i<scores.length; i++) {
			//최고점인지 체크
				if(scores[i] >= scoreTop) {
				scoreTop =scores[i];
				indexTop =i;
			}
				//최저점 최그
				if(scores[i] <= scoreBottom) {
					scoreBottom =scores[i];
					indexBottom = i;
		}
		}
			//5.출력하기
			//Top Score : xx.x(이름)
			// BOttom Score :xx.x(이름)
		Mu.p("결고 디스플레이");
		Mu.p("Top Score : " + scoreTop + "(" + names[indexTop]+")");
		Mu.p("BOttom Score " + scoreBottom + "(" + names[indexBottom]+")");
			
		}
	
		
		
		
	}


