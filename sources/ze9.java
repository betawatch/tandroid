// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ze9 extends us5 {
    public static final ze9 n;
    public final transient uv7 e;
    public final transient int f;
    public transient ts5 h;

    static {
        uv7 uv7Var = new uv7();
        uv7Var.d(3);
        n = new ze9(uv7Var);
    }

    public ze9(uv7 uv7Var) {
        this.e = uv7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = uv7Var.c;
            if (i >= i2) {
                this.f = twe.d(j);
                return;
            } else {
                v2f.j(i, i2);
                j += uv7Var.b[i];
                i++;
            }
        }
    }

    @Override // es5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
