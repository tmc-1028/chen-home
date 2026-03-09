package com.chen.demo;

import java.util.Scanner;

public class MovieOperator {
    private Movie[] movies;

    public MovieOperator(Movie[] movies) {
        this.movies = movies;

    }

//打印所有电影信息
    public void printALLMovie() {
        System.out.println("=============全部电影信息如下===============");
        for (int i = 0; i < movies.length; i++) {
            Movie m = movies[i];//等价于movie[i].getId()
            System.out.println(m.getId() + "\t " + m.getName() + "\t " + m.getPrice() + "\t " + m.getActor());
        }

    }
//
    public void SearchMovieById() {
        System.out.println("请输入要查询的编号：");
        int id = new Scanner(System.in).nextInt();
        //遍历每个电影对象
        for (int i = 0; i < movies.length; i++) {
            Movie m = movies[i];
            if (id == m.getId()) {
                System.out.println(m.getId() + "\t " + m.getName() + "\t " + m.getPrice() + "\t " + m.getActor());
                return;
            }
        }
        System.out.println("没有找到该编号");

    }
}
