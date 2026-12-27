// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class zm1 extends en1 {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public zm1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // en1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((en1) obj).b(c);
        }
    }

    @Override // en1
    public final en1 c() {
        switch (this.a) {
            case 1:
                return (en1) this.b;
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
                    sb.append(en1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((en1) obj) + ".negate()";
        }
    }

    public zm1(en1 en1Var) {
        this.b = en1Var;
    }
}
