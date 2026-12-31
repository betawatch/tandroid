// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wk1 extends yk1 {
    public static final wk1 c = new wk1("CharMatcher.any()", (byte) 0);
    public static final wk1 d = new wk1("CharMatcher.ascii()", (byte) 1);
    public static final wk1 e = new wk1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final wk1 f = new wk1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public wk1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // cl1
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

    @Override // yk1, cl1
    public final cl1 c() {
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
