package frame4febmockpractice;

import java.util.Random;

public class RandomeNum {
	public static void main(String[] args) {
		
		Random ran=new Random();
		int num = ran.nextInt(1000);
		System.out.println(num);
	}

}
