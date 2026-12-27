// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zq9 extends d16 {
    public static final zq9 n;
    public final transient q68 e;
    public final transient int f;
    public transient c16 h;

    static {
        q68 q68Var = new q68();
        q68Var.d(3);
        n = new zq9(q68Var);
    }

    public zq9(q68 q68Var) {
        this.e = q68Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = q68Var.c;
            if (i >= i2) {
                this.f = wxg.e(j);
                return;
            } else {
                i4h.j(i, i2);
                j += q68Var.b[i];
                i++;
            }
        }
    }

    @Override // o06
    public final boolean m() {
        throw null;
    }

    @Override // d16
    public final f16 o() {
        c16 c16Var = this.h;
        if (c16Var != null) {
            return c16Var;
        }
        c16 c16Var2 = new c16(this, (byte) 1);
        this.h = c16Var2;
        return c16Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
