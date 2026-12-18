// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xm2 implements o9a {
    public final o9a a;
    public final boolean b;
    public boolean c;
    public final /* synthetic */ ym2 d;

    public xm2(ym2 ym2Var, o9a o9aVar, boolean z) {
        this.d = ym2Var;
        this.a = o9aVar;
        this.b = z;
    }

    @Override // o9a
    public final int a() {
        int a = this.a.a();
        if (this.d.s != Long.MIN_VALUE) {
            a |= 1;
        }
        return this.b ? (a & (-3)) | 4 : a;
    }

    @Override // o9a
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        ym2 ym2Var = this.d;
        if (ym2Var.a()) {
            return -3;
        }
        boolean z = ym2Var.x;
        o9a o9aVar = this.a;
        if (z) {
            int b = o9aVar.b(bb4Var, xd3Var, i);
            if (b != -5) {
                return b;
            }
            ym2.d(bb4Var, ym2Var.r, ym2Var.s);
            return -5;
        }
        if (this.c) {
            xd3Var.setFlags(4);
            return -4;
        }
        long v = ym2Var.v();
        int b2 = o9aVar.b(bb4Var, xd3Var, i);
        if (ym2Var.n != -9223372036854775807L && b2 != -3) {
            ym2Var.n = -9223372036854775807L;
        }
        if (b2 == -5) {
            ym2.d(bb4Var, ym2Var.r, ym2Var.s);
            return -5;
        }
        long j = ym2Var.s;
        if (j == Long.MIN_VALUE || ((b2 != -4 || xd3Var.e < j) && !(b2 == -3 && v == Long.MIN_VALUE && !xd3Var.d))) {
            return b2;
        }
        xd3Var.clear();
        xd3Var.setFlags(4);
        this.c = true;
        return -4;
    }

    @Override // o9a
    public final void g() {
        this.a.g();
    }

    @Override // o9a
    public final boolean k() {
        return !this.d.a() && this.a.k();
    }

    @Override // o9a
    public final int p(long j) {
        if (this.d.a()) {
            return -3;
        }
        return this.a.p(j);
    }
}
