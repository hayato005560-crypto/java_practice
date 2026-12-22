/*
 * java bronze 学習記録 04
 * 対象：第28問〜第48問
 * 内容：break / continue、無限ループ、拡張for文、配列、
 *       クラスとインスタンス、参照、コンストラクタ、this(...)、
 *       null・コンパイルエラー・実行時エラー
 *
 * このファイルは Java 21 で、そのままコンパイル・実行できる復習用コードです。
 * コンパイルエラーや無限ループになる例はコメントとして残しています。
 * 第28〜48問の学習内容を確認するため、一部は復習用の例に再構成しています。
 *
 * 実行（リポジトリ直下から）：
 *   javac src/JavaBronze04.java
 *   java -cp src JavaBronze04
 */
public class JavaBronze04 {

    public static void main(String[] args) {
        review28();
        review29();
        review30();
        review31();
        review32();
        review33();
        review34();
        review35();
        review36();
        review37();
        review38();
        review39();
        review40();
        review41();
        review42();
        review43();
        review44();
        review45();
        review46();
        review47();
        review48();
    }

    // 第28問：break は繰り返しを終了する。
    // 出力：1、2、終了
    private static void review28() {
        System.out.println("===== 第28問：break =====");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                break;
            }
            System.out.println(i);
        }
        System.out.println("終了");
    }

    // 第29問：continue は「今回の繰り返し」だけを飛ばす。
    // 出力：1、2、4、5、終了
    private static void review29() {
        System.out.println("===== 第29問：continue =====");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println(i);
        }
        System.out.println("終了");
    }

    // 第30問：while の continue では、次の繰り返しに進む前に
    // カウンターを更新できているか確認する。
    // 出力：1、3、4
    private static void review30() {
        System.out.println("===== 第30問：while と continue =====");
        int number = 1;
        while (number < 5) {
            if (number == 2) {
                number++; // 更新してから continue
                continue;
            }
            System.out.println(number);
            number++;
        }
    }

    // 第31問：continue の前に更新しないと、無限ループになる場合がある。
    // 無限ループの例は実行できないようコメントアウトする。
    private static void review31() {
        System.out.println("===== 第31問：無限ループに注意 =====");

        // int number = 1;
        // while (number < 5) {
        //     System.out.println(number);
        //     if (number == 2) {
        //         continue; // number が 2 のまま繰り返される
        //     }
        //     number++;
        // }

        System.out.println("更新処理を飛ばすと、同じ値のまま繰り返す場合がある");
    }

    // 第32問：拡張for文（enhanced for）は配列の要素を順番に取得する。
    // 出力：12
    private static void review32() {
        System.out.println("===== 第32問：拡張for文 =====");
        int[] numbers = {2, 4, 6};
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println(sum);
    }

    // 第33問：拡張for文で int のループ変数を書き換えても、
    // 元の int 配列の要素は書き換わらない。
    // 出力：1、2、3
    private static void review33() {
        System.out.println("===== 第33問：拡張for文と値の変更 =====");
        int[] numbers = {1, 2, 3};
        for (int number : numbers) {
            number += 5; // ループ変数だけが変わる
        }
        for (int number : numbers) {
            System.out.println(number);
        }
    }

    // 第34問：配列の length と、添字の範囲 0〜length-1 を確認する。
    // 出力：10、20、30
    private static void review34() {
        System.out.println("===== 第34問：配列と length =====");
        int[] numbers = {10, 20, 30};
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
        // numbers[numbers.length] は範囲外：実行時に例外が発生する。
    }

    // 第35問：クラスは設計図。new で初めてインスタンスを生成する。
    private static void review35() {
        System.out.println("===== 第35問：クラスとインスタンス =====");
        class Dog {
            String name = "ポチ";
        }
        Dog dog = new Dog();
        System.out.println(dog.name); // ポチ
    }

    // 第36問：new を2回使えば、異なるインスタンスを2つ生成する。
    private static void review36() {
        System.out.println("===== 第36問：別々のインスタンス =====");
        class Dog {
            String name = "ポチ";
        }
        Dog dog1 = new Dog();
        Dog dog2 = new Dog();
        dog1.name = "シロ";
        System.out.println(dog2.name); // ポチ
    }

    // 第37問：dog2 = dog1 はインスタンスの複製ではない。
    // 2つの参照変数が同じインスタンスを指す。
    private static void review37() {
        System.out.println("===== 第37問：参照の共有 =====");
        class Dog {
            String name = "ポチ";
        }
        Dog dog1 = new Dog();
        Dog dog2 = dog1;
        dog1.name = "シロ";
        System.out.println(dog2.name); // シロ
    }

    // 第38問：代入によって参照先を変えても、以前のインスタンスは変わらない。
    private static void review38() {
        System.out.println("===== 第38問：参照先の変更 =====");
        class Dog {
            String name = "ポチ";
        }
        Dog dog1 = new Dog();
        Dog dog2 = dog1;
        dog1 = new Dog(); // dog1 だけが新しいインスタンスを参照
        dog1.name = "クロ";
        System.out.println(dog2.name); // ポチ
        System.out.println(dog1.name); // クロ
    }

    // 第39問：参照変数への代入は、その時点の参照先を共有する。
    // その後 dog1 に new で別の参照先を代入しても、dog2 はそのまま。
    private static void review39() {
        System.out.println("===== 第39問：参照の代入と再代入 =====");
        class Dog {
            String name = "ポチ";
        }
        Dog dog1 = new Dog();
        Dog dog2 = dog1;
        dog1.name = "シロ";
        dog1 = new Dog();
        System.out.println(dog2.name); // シロ（前のインスタンス）
        System.out.println(dog1.name); // ポチ（新しいインスタンス）
    }

    // 第40問：new Dog() はインスタンスを1つ作り、Dog() を実行する。
    // コンストラクタそのものが別のインスタンスを作るわけではない。
    private static void review40() {
        System.out.println("===== 第40問：コンストラクタの基本 =====");
        class Dog {
            String name;
            Dog() {
                name = "ポチ";
            }
        }
        Dog dog = new Dog();
        System.out.println(dog.name); // ポチ
    }

    // 第41問：コンストラクタの引数でインスタンスの初期値を設定する。
    private static void review41() {
        System.out.println("===== 第41問：引数付きコンストラクタ =====");
        class Dog {
            String name;
            Dog(String dogName) {
                name = dogName;
            }
        }
        Dog dog1 = new Dog("ポチ");
        Dog dog2 = new Dog("シロ");
        dog1.name = "クロ";
        System.out.println(dog2.name); // シロ
    }

    // 第42問：引数付きコンストラクタを定義すると、
    // 引数なしのデフォルトコンストラクタは自動では作られない。
    private static void review42() {
        System.out.println("===== 第42問：コンストラクタとコンパイルエラー =====");
        class Dog {
            String name;
            Dog(String dogName) {
                name = dogName;
            }
        }
        // Dog dog = new Dog(); // コンパイルエラー：Dog() が定義されていない
        Dog dog = new Dog("ポチ");
        System.out.println(dog.name); // ポチ
    }

    // 第43問：引数の異なるコンストラクタを複数定義できる。
    // これをコンストラクタのオーバーロードという。
    private static void review43() {
        System.out.println("===== 第43問：コンストラクタのオーバーロード =====");
        class Dog {
            String name;
            Dog() {
                name = "ポチ";
            }
            Dog(String dogName) {
                name = dogName;
            }
        }
        Dog dog1 = new Dog();
        Dog dog2 = new Dog("シロ");
        System.out.println(dog1.name); // ポチ
        System.out.println(dog2.name); // シロ
    }

    // 第44問：this(...) は同じインスタンスの別のコンストラクタを呼ぶ。
    // 新しいインスタンスをさらに作るわけではない。
    private static void review44() {
        System.out.println("===== 第44問：this(\"ポチ\") =====");
        class Dog {
            String name;
            Dog() {
                this("ポチ");
            }
            Dog(String dogName) {
                name = dogName;
            }
        }
        Dog dog = new Dog();
        System.out.println(dog.name); // ポチ
    }

    // 第45問：this(2) は int 型を受け取るコンストラクタを呼ぶ。
    private static void review45() {
        System.out.println("===== 第45問：this と引数の型 =====");
        class Dog {
            String name;
            Dog() {
                this(2);
            }
            Dog(String dogName) {
                name = dogName;
            }
            Dog(int number) {
                name = "犬" + number;
            }
        }
        Dog dog = new Dog();
        System.out.println(dog.name); // 犬2
    }

    // 第46問：初期化していない参照型の「フィールド」は null になる。
    // null はそれ自体ではコンパイルエラーでも実行時エラーでもない。
    private static void review46() {
        System.out.println("===== 第46問：フィールドの初期値 null =====");
        class Dog {
            String name;
            Dog() {
            }
        }
        Dog dog = new Dog();
        System.out.println(dog.name); // null

        // 注意：ローカル変数は、代入前に使用するとコンパイルエラー。
        // String localName;
        // System.out.println(localName);
    }

    // 第47問：引数を受け取っても使わず、this() を呼ぶことができる。
    private static void review47() {
        System.out.println("===== 第47問：this() によるコンストラクタ呼び出し =====");
        class Dog {
            String name;
            Dog() {
                name = "ポチ";
            }
            Dog(String dogName) {
                this();
            }
        }
        Dog dog = new Dog("シロ");
        System.out.println(dog.name); // ポチ
    }

    // 第48問：null に対してインスタンスメソッドを呼ぶと、
    // 実行時に NullPointerException が発生する。
    // 復習用なので例外を捕捉し、最後まで実行できるようにしている。
    private static void review48() {
        System.out.println("===== 第48問：null と実行時エラー =====");
        class Dog {
            String name;
        }
        Dog dog = new Dog();
        try {
            System.out.println(dog.name.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException：null に対して length() を呼んだ");
        }

        // これとは違い、コンパイルエラーは実行前に検出される。
        // int number = "ポチ"; // 型が合わないのでコンパイルエラー
    }
}
