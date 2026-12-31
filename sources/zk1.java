// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zk1 extends yk1 {
    public final /* synthetic */ byte a;
    public final char b;

    public /* synthetic */ zk1(char c, byte b) {
        this.a = b;
        this.b = c;
    }

    @Override // cl1
    public final boolean b(char c) {
        switch (this.a) {
            case 0:
                if (c == this.b) {
                }
                break;
            default:
                if (c != this.b) {
                }
                break;
        }
        return false;
    }

    @Override // yk1, cl1
    public final cl1 c() {
        switch (this.a) {
            case 0:
                return new zk1(this.b, (byte) 1);
            default:
                return new zk1(this.b, (byte) 0);
        }
    }

    public final String toString() {
        byte b = this.a;
        char c = this.b;
        switch (b) {
            case 0:
                return "CharMatcher.is('" + cl1.d(c) + "')";
            default:
                return "CharMatcher.isNot('" + cl1.d(c) + "')";
        }
    }
}
