/*
 * Java Bronze 学習記録 02
 * 対象：第6問〜第19問と追加復習
 *
 * 主な学習内容
 * 1. 演算子の優先順位と結合規則
 * 2. 論理演算子と短絡評価
 * 3. 条件演算子と前置・後置インクリメント
 * 4. switch文、break、default、フォールスルー
 * 5. switchで使用できる型とcaseラベルの定数式
 *
 * コンパイルエラーになる例はコメントにしてあるため、
 * このファイル全体はJava 21でコンパイル・実行できる。
 */
public class JavaBronze02 {

    public static void main(String[] args) {
        reviewOperators();
        reviewLogicalOperators();
        reviewConditionalOperator();
        reviewSwitchBasics();
        reviewSwitchTypes();
        reviewConstantExpressions();
    }

    /*
     * 演算子の優先順位（Operator Precedence／オペレーター・プレシデンス）
     * 結合規則（Associativity／アソシアティビティ）
     *
     * ・* / % は + - より優先順位が高い。
     * ・* / % は同じ優先順位で、左結合。
     * ・括弧があれば、その中の式を優先する。
     */
    public static void reviewOperators() {
        System.out.println("===== 演算子の優先順位 =====");

        // 第6問：10 + (4 * 3) - (8 / 2) = 18
        int q06 = 10 + 4 * 3 - 8 / 2;
        System.out.println("第6問: " + q06); // 18

        // 第7問：(20 / 5) * 2 + (7 % 4) = 11
        int q07 = 20 / 5 * 2 + 7 % 4;
        System.out.println("第7問: " + q07); // 11

        // 第7問・追加復習：((18 / 3) * 2) % 5 = 2
        int q07Extra = 18 / 3 * 2 % 5;
        System.out.println("第7問・復習: " + q07Extra); // 2

        // 第8問：8 + (3 * 2) - ((8 - 3) % 3) = 12
        int q08 = 8 + 3 * 2 - (8 - 3) % 3;
        System.out.println("第8問: " + q08); // 12
    }

    /*
     * 論理AND（Logical AND／ロジカル・アンド）：&&
     * 論理OR （Logical OR／ロジカル・オア）：||
     * 短絡評価（Short-circuit Evaluation／ショートサーキット・エバリュエーション）
     * 副作用（Side Effect／サイド・エフェクト）
     *
     * ・&& は左右ともtrueならtrue。左がfalseなら右を評価しない。
     * ・|| は一方でもtrueならtrue。左がtrueなら右を評価しない。
     * ・&& は || より優先順位が高い。
     * ・評価されなかった ++ の副作用は発生しない。
     */
    public static void reviewLogicalOperators() {
        System.out.println("\n===== 論理演算子と短絡評価 =====");

        // 第9問：(true && false) || true = true
        int a09 = 10;
        int b09 = 5;
        int c09 = 3;
        boolean q09 = a09 > b09 && b09 < c09 || a09 == 10;
        System.out.println("第9問: " + q09); // true

        // 第9問・追加復習：false || true = true
        int a09Extra = 5;
        int b09Extra = 10;
        boolean q09Extra = a09Extra > 8 || b09Extra >= 10;
        System.out.println("第9問・復習: " + q09Extra); // true

        // 第10問：左側がtrueなので、|| の右側は評価されない。
        int a10 = 6;
        int b10 = 7;
        int c10 = 2;
        boolean q10 = a10 > 5 || b10 > 5 && c10 > 3;
        System.out.println("第10問: " + q10); // true

        // 第11問：a11 > 5 がfalse。&& の右側 ++b11 は実行されない。
        // b11は2のままなので、最後の b11 == 2 はtrue。
        int a11 = 4;
        int b11 = 2;
        boolean q11 = a11 > 5 && ++b11 > 2 || b11 == 2;
        System.out.println("第11問 b: " + b11);         // 2
        System.out.println("第11問 result: " + q11); // true

        // 第11問・追加復習：|| の左側がtrueなので ++b は実行されない。
        int a11Extra = 8;
        int b11Extra = 2;
        boolean q11Extra = a11Extra > 5 || ++b11Extra > 2;
        System.out.println("第11問・復習 b: " + b11Extra);         // 2
        System.out.println("第11問・復習 result: " + q11Extra); // true
    }

    /*
     * 条件演算子（Conditional Operator／コンディショナル・オペレーター）
     * 三項演算子（Ternary Operator／ターナリー・オペレーター）
     *
     * 条件 ? trueの場合の式 : falseの場合の式
     * 選ばれた側の式だけが評価される。
     *
     * 後置インクリメント a++：増加前の値を式の結果として使う。
     * 前置インクリメント ++a：増加後の値を式の結果として使う。
     */
    public static void reviewConditionalOperator() {
        System.out.println("\n===== 条件演算子とインクリメント =====");

        // 第12問：8 > 5 なので、8 + 2 = 10
        int a12 = 8;
        int b12 = 5;
        int q12 = a12 > b12 ? a12 + 2 : b12 + 2;
        System.out.println("第12問: " + q12); // 10

        // 第13問：条件はfalseなので b13++ を評価する。
        // resultには増加前の7が入り、b13自身は8になる。
        int a13 = 4;
        int b13 = 7;
        int q13 = a13 > b13 ? ++a13 : b13++;
        System.out.println("第13問 a: " + a13);         // 4
        System.out.println("第13問 b: " + b13);         // 8
        System.out.println("第13問 result: " + q13); // 7

        // 第13問・追加復習：条件はtrueなので a13Extra++ を評価する。
        // resultには増加前の3が入り、a13Extra自身は4になる。
        int a13Extra = 3;
        int b13Extra = 6;
        int q13Extra = a13Extra < b13Extra ? a13Extra++ : ++b13Extra;
        System.out.println("第13問・復習 a: " + a13Extra);         // 4
        System.out.println("第13問・復習 b: " + b13Extra);         // 6
        System.out.println("第13問・復習 result: " + q13Extra); // 3
    }

    /*
     * switch文（Switch Statement／スイッチ・ステートメント）
     * フォールスルー（Fall-through／フォールスルー）
     * 文字列連結（String Concatenation／ストリング・コンカテネーション）
     *
     * ・一致するcaseから処理を開始する。
     * ・一致するcaseがなければdefaultから開始する（defaultがある場合）。
     * ・どちらもなければswitch内を実行せず抜ける。
     * ・breakがなければ後続のcase/defaultにもそのまま進む。
     * ・Stringの += は文字列を連結する。
     */
    public static void reviewSwitchBasics() {
        System.out.println("\n===== switch文の基本 =====");

        // 第14問：case 2から開始し、breakでswitchを抜ける。
        int number14 = 2;
        String result14 = "不明";
        switch (number14) {
            case 1:
                result14 = "A";
                break;
            case 2:
                result14 = "B";
                break;
            case 3:
                result14 = "C";
                break;
            default:
                result14 = "D";
        }
        System.out.println("第14問: " + result14); // B

        // 第15問：case 2にbreakがないのでcase 3まで続く。
        int number15 = 2;
        String result15 = "";
        switch (number15) {
            case 1:
                result15 += "A";
                break;
            case 2:
                result15 += "B";
            case 3:
                result15 += "C";
                break;
            default:
                result15 += "D";
        }
        System.out.println("第15問: " + result15); // BC

        // 第16問：case 4がないのでdefaultから開始する。
        // defaultにbreakがないためcase 3まで続く。
        int number16 = 4;
        String result16 = "";
        switch (number16) {
            case 1:
                result16 += "A";
                break;
            default:
                result16 += "D";
            case 3:
                result16 += "C";
                break;
        }
        System.out.println("第16問: " + result16); // DC

        // 第16問・追加復習：case 3に一致するのでdefaultからは始まらない。
        int number16Extra = 3;
        String result16Extra = "";
        switch (number16Extra) {
            case 1:
                result16Extra += "A";
                break;
            default:
                result16Extra += "D";
            case 3:
                result16Extra += "C";
                break;
        }
        System.out.println("第16問・復習: " + result16Extra); // C

        // 一致するcaseもdefaultもない場合、エラーにはならない。
        int noMatch = 5;
        switch (noMatch) {
            case 1:
                System.out.println("A");
                break;
            case 2:
                System.out.println("B");
                break;
        }
        System.out.println("一致するcase・defaultなし: 終了");
    }

    /*
     * セレクタ式（Selector Expression／セレクター・エクスプレッション）
     * Java 21の基本的なswitch文で使用できる型：
     * byte、short、char、int、これらのラッパー型、String、enum
     * 使用できない型：long、float、double、boolean
     *
     * 文字リテラル（Character Literal）：'A'（char型）
     * 文字列リテラル（String Literal）："A"（String型）
     */
    public static void reviewSwitchTypes() {
        System.out.println("\n===== switchに指定できる型 =====");

        // 第17問：doubleはswitchの判定対象として使用できない。
        // 次のコードはコンパイルエラーになるため、実行しない。
        /*
        double number17 = 2.0;
        switch (number17) {
            case 2:
                System.out.println("B");
                break;
        }
        */
        System.out.println("第17問: double型のswitchはコンパイルエラー");

        // 第18問：String型は使用できる。文字列はダブルクォートで囲む。
        String number18 = "2";
        switch (number18) {
            case "1":
                System.out.println("第18問: A");
                break;
            case "2":
                System.out.println("第18問: B"); // B
                break;
            default:
                System.out.println("第18問: C");
        }
    }

    /*
     * 定数式（Constant Expression／コンスタント・エクスプレッション）
     * 定数変数（Constant Variable／コンスタント・バリアブル）
     *
     * ・switchの判定対象には、通常の変数を使える。
     * ・従来形式のcaseラベルにはコンパイル時に値が確定する式が必要。
     * ・finalは再代入禁止だが、finalだけでは定数式とは限らない。
     * ・基本型またはString型のfinal変数を定数式で初期化すると、
     *   その変数も定数式の中で使用できる。
     */
    public static void reviewConstantExpressions() {
        System.out.println("\n===== caseラベルと定数式 =====");

        // 第19問：通常の変数targetはcaseラベルに使用できない。
        int number19 = 2;
        /*
        int target = 2;
        switch (number19) {
            case target: // コンパイルエラー：定数式ではない
                System.out.println("A");
                break;
        }
        */
        System.out.println("第19問: 通常の変数targetはcaseに使えない");

        // final + 定数式による初期化ならcaseラベルに使える。
        final int constantTarget = 2;
        switch (number19) {
            case constantTarget:
                System.out.println("第19問・修正版: A"); // A
                break;
            default:
                System.out.println("第19問・修正版: B");
        }

        // finalでも、通常の変数を使って初期化すると定数変数ではない。
        /*
        int a = 10;
        final int b = a + 5;
        switch (15) {
            case b: // コンパイルエラー：bは定数式ではない
                break;
        }
        */

        // 10 + 5 は定数式。final int c はcaseに指定できる。
        final int c = 10 + 5;
        switch (15) {
            case c:
                System.out.println("定数式 c: 15");
                break;
        }

        // 定数変数を使った計算も、コンパイル時に値が確定する。
        final int x = 10;
        final int y = x + 5;
        final int z = y + 5;
        switch (z) {
            case z:
                System.out.println("定数式 z: " + z); // 20
                break;
        }
    }
}
