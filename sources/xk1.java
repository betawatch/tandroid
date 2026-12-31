// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class xk1 extends cl1 {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public xk1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // cl1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((cl1) obj).b(c);
        }
    }

    @Override // cl1
    public final cl1 c() {
        switch (this.a) {
            case 1:
                return (cl1) this.b;
            default:
                return super.c();
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
                for (char c : (char[]) obj) {
                    sb.append(cl1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((cl1) obj) + ".negate()";
        }
    }

    public xk1(cl1 cl1Var) {
        this.b = cl1Var;
    }
}
