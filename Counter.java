public class Counter {
static int count = 0; public static int getCount() { return count; }
public static void incrementCount() { count++; }
}
// staticフィールドとメソッド インスタンス変数名.staticメソッド名で
// incrementCount()を呼出す