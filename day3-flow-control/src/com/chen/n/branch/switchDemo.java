package com.chen.n.branch;

public class switchDemo {
    public static void main(String[] args) {
        recommendBook1('男');
    }
    //根据性别的不同,分别推荐一本书
    public static void recommendBook(char sex){
        switch (sex){
            case '男':
                System.out.println("推荐《java从入门到精通》");
                break;
            case '女':
                System.out.println("推荐《java从入门到放弃》");
                break;
            default:
                System.out.println("没有推荐");
        }
    }
    public static void recommendBook1(char sex){
        switch(sex){
            case('男'):
                System.out.println("推荐《java从入门到精通》");
                break;
                case('女'):
                System.out.println("推荐《java从入门到放弃》");
                break;
                default:
                System.out.println("没有推荐");
        }

    }
}
