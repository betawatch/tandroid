// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ym1 extends an1 {
    public static final ym1 c = new ym1("CharMatcher.any()", (byte) 0);
    public static final ym1 d = new ym1("CharMatcher.ascii()", (byte) 1);
    public static final ym1 e = new ym1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final ym1 f = new ym1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public ym1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // en1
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

    @Override // an1, en1
    public final en1 c() {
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
