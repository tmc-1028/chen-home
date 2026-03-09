package com.chen.demo;

public class Test {
    public static void main(String[] args) {
        Movie[] movies = new Movie[6];
        movies[0] = new Movie(1,"唐顿庄园",9.5,"汤姆·汉克斯");
        movies[1] = new Movie(2,"夏洛特烦恼",9.5,"沈腾");
        movies[2] = new Movie(3,"流浪地球",9.5,"吴京");
        movies[3] = new Movie(4,"战狼2",9.5,"吴京");
        movies[4] = new Movie(5,"让子弹飞",9.5,"姜文");
        movies[5] = new Movie(6,"人生大事",9.5,"朱一龙");
        MovieOperator mo=new MovieOperator(movies);
        mo.printALLMovie();  //
        mo.SearchMovieById();



    }
}
