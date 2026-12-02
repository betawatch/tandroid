// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
