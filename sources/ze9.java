// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ze9 extends ts5 {
    public static final ze9 n;
    public final transient uv7 e;
    public final transient int f;
    public transient ss5 h;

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
                this.f = uwe.d(j);
                return;
            } else {
                w2f.j(i, i2);
                j += uv7Var.b[i];
                i++;
            }
        }
    }

    @Override // ds5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
