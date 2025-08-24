package animal;

public class Review04 {

    public static void main(String[] args) {
        //インスタンス一つ目
        Human tanaka = new Human("田中太郎",25,"電車");

        //sayとthinkの実行
        tanaka.say();
        tanaka.think();

        //インスタンス2つ目
        Human suzuki = new Human("鈴木太郎",30,"野球");

        //sayとthinkの実行
        suzuki.say();
        suzuki.think();

        //インスタンス３つ目
        Human sato = new Human("佐藤花子",20,"映画");

        //sayとthinkの実行
        sato.say();
        sato.think();
    }



}


