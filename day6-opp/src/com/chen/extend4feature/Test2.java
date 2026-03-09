package com.chen.extend4feature;

public class Test2 {
    public static void main(String[] args) {
        Zi zi = new Zi();
        zi.show();

    }
}
    class Fu{
        String name="fu的name";

    }

    class Zi extends Fu{
        String name="zi的name";
        public void show(){
            String name="show的name";
            System.out.println(name);
            System.out.println(this.name);
            System.out.println(super.name);
        }

    }

