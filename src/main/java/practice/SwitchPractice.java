package main.java.practice;

import java.util.Scanner;

public class SwitchPractice {
    public static void main(String[] args) {
        // 判断进入简单 or 复杂game🎮
        Scanner sc = new Scanner(System.in);
        System.out.println("您选择简单 or 复杂的game？");
        String input = sc.nextLine();

        if (input.equals("简单")) {
            simpleRPS();
        } else if (input.equals("复杂")) {
            advancedRPS();
        } else {
            System.out.println("您输入的值有误，请重新输入：");
        }
    }

    public static void simpleRPS() {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入：✊、✂️、布");
        String input = sc.nextLine();

        int user;
        switch (input) {
            case "石头" -> user = 0;
            case "剪子" -> user = 1;
            case "布" -> user = 2;
            default -> {
                //输入不合法，直接退出
                System.out.println("输入无效");
                return;
            }
        }
        //电脑随机生成 0～2
        int comp = (int) (Math.random() * 3);

        // 显示电脑出招
        System.out.println("电脑出：" + (comp == 0 ? "石头" : comp == 1 ? "剪子" : "布"));

        //结果计算：（user - comp + 3） % 3
        //0=平局 1=用户输 2=用户赢
        switch ((user - comp + 3) % 3) {
            case 0:
                System.out.println("平局");
                break;
            case 1:
                System.out.println("你输了");
                break;
            case 2:
                System.out.println("你赢了");
                break;
        }
    }

    public static void advancedRPS() {

    }
}
