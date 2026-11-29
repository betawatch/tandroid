// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zk1 extends bl1 {
    public static final zk1 c = new zk1("CharMatcher.any()", (byte) 0);
    public static final zk1 d = new zk1("CharMatcher.ascii()", (byte) 1);
    public static final zk1 e = new zk1("CharMatcher.javaIsoControl()", (byte) 2);
    public static final zk1 f = new zk1("CharMatcher.none()", (byte) 3);
    public final String a;
    public final /* synthetic */ byte b;

    public zk1(String str, byte b) {
        this.b = b;
        this.a = str;
    }

    @Override // fl1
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

    @Override // bl1, fl1
    public final fl1 c() {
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
