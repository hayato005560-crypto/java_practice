
/*
 * Java Bronze 学習記録 01
 *
 * 学習内容：
 * 1. 変数と算術演算
 * 2. 整数除算とキャスト
 * 3. 後置インクリメント
 * 4. 複合代入演算子
 * 5. 前置・後置インクリメントの組み合わせ
 * 6. 追加復習問題
 *
 * 重要な技術用語：
 * ・式の評価（Expression Evaluation）
 * ・整数除算（Integer Division）
 * ・キャスト（Cast）
 * ・インクリメント演算子（Increment Operator）
 * ・複合代入演算子（Compound Assignment Operator）
 */

public class JavaBronze01 {

    public static void main(String[] args) {

        System.out.println("===== 第1問：変数と算術演算 =====");
        review01();

        System.out.println("\n===== 第2問：整数除算とキャスト =====");
        review02();

        System.out.println("\n===== 第3問：後置インクリメント =====");
        review03();

        System.out.println("\n===== 第4問：複合代入演算子 =====");
        review04();

        System.out.println("\n===== 第5問：前置・後置の組み合わせ =====");
        review05();

        System.out.println("\n===== 追加復習1：後置インクリメント =====");
        practice01();

        System.out.println("\n===== 追加復習2：前置と後置 =====");
        practice02();

        System.out.println("\n===== 追加復習3：掛け算との組み合わせ =====");
        practice03();
    }

    /*
     * 第1問：変数と算術演算
     *
     * 技術用語：
     * ・変数の宣言（Variable Declaration）
     * ・初期化（Initialization）
     * ・式の評価（Expression Evaluation）
     *
     * 学習ポイント：
     * printlnの引数に計算式を渡すと、
     * 式が評価され、その結果が表示される。
     *
     * 期待結果：15
     */
    public static void review01() {
        int number = 10;

        System.out.println(number + 5);
    }

    /*
     * 第2問：整数除算とキャスト
     *
     * 技術用語：
     * ・整数除算（Integer Division）
     * ・キャスト（Cast）
     * ・暗黙の型変換（Implicit Conversion）
     *
     * 学習ポイント：
     * int / int の計算結果はint型になる。
     *
     * double型の変数へ代入しても、
     * 整数除算で失われた小数部分は戻らない。
     *
     * (double)で明示的に型変換すると、
     * 小数を含む除算ができる。
     *
     * 期待結果：
     * 3.0
     * 3.5
     */
    public static void review02() {
        int a = 7;
        int b = 2;

        double result = a / b;
        double castResult = (double) a / b;

        System.out.println(result);
        System.out.println(castResult);
    }

    /*
     * 第3問：後置インクリメント
     *
     * 技術用語：
     * ・インクリメント演算子（Increment Operator）
     * ・後置インクリメント（Post-increment）
     *
     * 学習時の間違い：
     * ++は足す値が指定されていないので、
     * エラーになると考えていた。
     *
     * 正しい理解：
     * ++は変数の値を1増やす演算子。
     *
     * a++は増加前の値を式の結果として使い、
     * 変数a自身は1増える。
     *
     * 期待結果：
     * a = 6
     * b = 5
     */
    public static void review03() {
        int a = 5;
        int b = a++;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    /*
     * 第4問：複合代入演算子
     *
     * 技術用語：
     * ・複合代入演算子（Compound Assignment Operator）
     * ・後置インクリメント（Post-increment）
     *
     * 学習ポイント：
     * a += b++ は、今回の例では
     * a = a + b++ と同じ結果になる。
     *
     * b++の式の値は増加前の3。
     * 変数b自身は4になる。
     *
     * そのためaには4 + 3 = 7が入る。
     *
     * 期待結果：
     * a = 7
     * b = 4
     */
    public static void review04() {
        int a = 4;
        int b = 3;

        a += b++;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    /*
     * 第5問：前置・後置の組み合わせ
     *
     * 技術用語：
     * ・前置インクリメント（Pre-increment）
     * ・後置インクリメント（Post-increment）
     *
     * 学習時の間違い：
     * x++では増加後の値を使い、
     * ++yでは増加前の値を使うと考えていた。
     *
     * 正しい理解：
     * x++ → 増加前の値を式に使用 使ってから増やす
     * ++y → 増加後の値を式に使用 増やしてから使う
     *
     * 今回の計算：
     * x++ の式の値は5、x自身は6になる。
     * ++yの式の値は3、y自身も3になる。
     *
     * result = 5 + 3 = 8
     *
     * 期待結果：
     * x = 6
     * y = 3
     * result = 8
     */
    public static void review05() {
        int x = 5;
        int y = 2;

        int result = x++ + ++y;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("result = " + result);
    }

    /*
     * 追加復習1
     *
     * 後置インクリメントの確認。
     *
     * 期待結果：
     * a = 11
     * b = 10
     */
    public static void practice01() {
        int a = 10;
        int b = a++;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    /*
     * 追加復習2
     *
     * 前置と後置を連続して使用する。
     *
     * 期待結果：
     * a = 7
     * b = 5
     * c = 7
     */
    public static void practice02() {
        int a = 5;
        int b = a++;
        int c = ++a;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }

    /*
     * 追加復習3
     *
     * 掛け算とインクリメントを組み合わせる。
     *
     * x++ → 計算に使う値は5
     * ++y → 計算に使う値は3
     *
     * result = 5 * 3 = 15
     *
     * 期待結果：
     * x = 6
     * y = 3
     * result = 15
     */
    public static void practice03() {
        int x = 5;
        int y = 2;

        int result = x++ * ++y;

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("result = " + result);
    }
}
