package step1;


class Animal{

    String name;
    public void shout(){
        System.out.println(this.name + "发出叫声");
    }

    public Animal(String name) {
        this.name = name;
    }
}

// ---------------------Begin------------------------
//编写Dog类继承Animal类，重写shout方法，增加superShout方法
class Dog extends Animal{
    public Dog(String name){
        super(name);
    }
    @Override
    public void shout(){
        System.out.println(this.name+"发出汪汪叫");
    }
    public void superShout(){
        super.shout();
    }
}



// ---------------------End------------------------



