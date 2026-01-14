package Example01;

import java.util.Scanner;

public class A {


	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		String answer = scan.next().toUpperCase();
		int[] count=new int[26];// 알파벳 26개 카운트할 배열 (A~Z)
		
		// 2) 한 글자씩 보면서 count에 누적
		for(int i = 0; i<answer.length(); i++) {
			char ch = answer.charAt(i);
			count[ch-'A']++;
		}
		
		int max =0;
		char result='?';

		for (int i=0; i<26; i++) {
			if(count[i]>max) { // 더 큰 최댓값 발견
				max = count[i];
				result=(char)(i+'A');// 인덱스를 다시 문자로
			}else if(count[i] == max) {
				result = '?';  // 최댓값이 또 있으면
			}
		}//for
		System.out.println(result);
	}


}
