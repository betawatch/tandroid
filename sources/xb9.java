// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xb9 extends yp5 {
    public static final xb9 n;
    public final transient rs7 e;
    public final transient int f;
    public transient xp5 h;

    static {
        rs7 rs7Var = new rs7();
        rs7Var.d(3);
        n = new xb9(rs7Var);
    }

    public xb9(rs7 rs7Var) {
        this.e = rs7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = rs7Var.c;
            if (i >= i2) {
                this.f = vse.d(j);
                return;
            } else {
                yye.j(i, i2);
                j += rs7Var.b[i];
                i++;
            }
        }
    }

    @Override // ip5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
