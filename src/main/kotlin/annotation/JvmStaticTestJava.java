package annotation;

public class JvmStaticTestJava {
    public void test() {
        JvmStaticTestKt.enableJvmStatic();

        /* Java에서는 JvmStatic이 붙지 않은 변수/메서드에 접근하려면 Companion을 통해야한다 */
        // JvmStaticTestKt.disableJvmStatic();
        JvmStaticTestKt.Companion.disableJvmStatic();
    }
}
