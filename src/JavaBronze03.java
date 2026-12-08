/*
 * java bronze 学習記録 03
 * 対象：第20問〜第27問
 * 内容：while文、do-while文、for文、変数のスコープ
 *
 * このファイルは、VS Codeでそのままコンパイル・実行できる復習用コードです。
 * コンパイルエラーになる学習例はコメントに残しています。
 */
public class JavaBronze03 {

    public static void main(String[] args) {
        review20();
        review21();
        review22();
        review23();
        review24();
        review25();
        review26();
        review27();
    }

    // 第20問：while文は、処理の前に条件を判定する。
    // 出力：1、2、3
    private static void review20() {
        System.out.println("===== 第20問：while文の基本 =====");
        int number = 1;

        while (number < 4) {
            System.out.println(number);
            number++;
        }
    }

    // 第21問：最初から条件がfalseなら、while文の中は一度も実行されない。
    // 出力：終了
    private static void review21() {
        System.out.println("===== 第21問：while文の実行回数 =====");
        int number = 5;

        while (number < 5) {
            System.out.println(number);
            number++;
        }

        System.out.println("終了");

        // 復習：numberを変更しないまま条件がtrueなら、無限ループになる。
        // int value = 1;
        // while (value < 5) {
        //     System.out.println(value);
        // }
    }

    // 第22問：do-while文は、処理の後に条件を判定するため最低1回実行する。
    // 出力：5、終了
    private static void review22() {
        System.out.println("===== 第22問：do-while文の基本 =====");
        int number = 5;

        do {
            System.out.println(number);
            number++;
        } while (number < 5);

        System.out.println("終了");
    }

    // 第23問：do-while文は、条件を判定する前に値を更新・表示する。
    // 出力：3、5、7
    private static void review23() {
        System.out.println("===== 第23問：do-while文の繰り返し =====");
        int number = 1;

        do {
            number += 2;
            System.out.println(number);
        } while (number < 6);
    }

    // 第24問：do-while文は最後にセミコロン（;）が必要。
    // 出力：3
    private static void review24() {
        System.out.println("===== 第24問：do-while文の構文 =====");
        int number = 1;

        do {
            number++;
        } while (number < 3); // 最後の「;」を忘れない

        System.out.println(number);

        // 元の問題（コンパイルエラーになる記述）：
        // do {
        //     number++;
        // } while (number < 3) // ← セミコロンがない
    }

    // 第25問：<= は「以下」。4も条件に含まれる。
    // 出力：1、2、3、4
    private static void review25() {
        System.out.println("===== 第25問：for文と以下の比較 =====");

        for (int i = 1; i <= 4; i++) {
            System.out.println(i);
        }
    }

    // 第26問：< は「未満」。5は条件に含まれない。
    // 出力：2、3、4
    private static void review26() {
        System.out.println("===== 第26問：for文と未満の比較 =====");

        for (int i = 2; i < 5; i++) {
            System.out.println(i);
        }
    }

    // 第27問：for文の初期化部分で宣言したiは、for文の外では参照できない。
    // 元の問題はコンパイルエラー。実行可能な部分だけを残している。
    // 出力：0、1、2
    private static void review27() {
        System.out.println("===== 第27問：変数のスコープ =====");

        for (int i = 0; i < 3; i++) {
            System.out.println(i);
        }

        // System.out.println(i); // コンパイルエラー：iはスコープ外
    }
}
