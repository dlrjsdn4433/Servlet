package com.ProjectNull.practice0717;

import java.util.Scanner;

public class Switcj {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int num = sc.nextInt();

        switch(num){
            case 1:
                System.out.println("입력하신 숫자는 1입니다.");
                break;
            case 2:
                System.out.println("입력하신 숫자는 2입니다.");
                break;
            case 3:System.out.println("입력하신 숫자는 3입니다.");
                break;
            case 4:System.out.println("입력하신 숫자는 4입니다.");
                break;
            default:
                System.out.println("1~4를 입력해주세요");
        }

        if (num==1){
            System.out.println("입력하신 숫자는 1입니다.");

        }else if(num==2){
            System.out.println("입력하신 숫자는 2입니다.");
        }else if(num==3){
            System.out.println("입력하신 숫자는 3입니다.");

        }else if(num==4){
            System.out.println("입력하신 숫자는 4입니다.");

        }else{
            System.out.println("1~4를 입력해주세요");

        }
    }
}
