// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zm1 extends bn1 {
    public static final zm1 c = new zm1("CharMatcher.any()", (byte) 0);
    public static final zm1 d = new zm1("CharMatcher.ascii()", (byte) 1);
    public static final zm1 e = new zm1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final zm1 f = new zm1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public zm1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // fn1
    public final boolean b(char c2) {
        switch (this.b) {
            case 0:
                return true;
            case 1:
                return c2 <= 127;
            case 2:
                return c2 <= 31 || (c2 >= 127 && c2 <= 159);
            default:
                return false;
        }
    }

    @Override // bn1, fn1
    public final fn1 c() {
        switch (this.b) {
            case 0:
                return f;
            case 3:
                return c;
            default:
                return super.c();
        }
    }

    public final String toString() {
        return this.a;
    }
}
