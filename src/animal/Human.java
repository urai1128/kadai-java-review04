package animal;

public class Human extends Animal implements Thinkable{

  //趣味の情報　フィールド
    private String hobby;

    //コンストラクタ
    public Human(String name, int age, String hobby) {
        super(name, age);  //親クラス＝Animalのコンストラクタを呼び起こし
        this.hobby = hobby; //hobbyの初期化
    }
      //thinkメソッドの実装
        @Override
        public void think() {

            System.out.println("私は" + hobby +"について考えています。");

        }
}




