// default package

import android.net.Uri;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xva extends h2c {
    public static final Object r = new Object();
    public final long e;
    public final long f;
    public final long g = -9223372036854775807L;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final yhf o;
    public final kz6 p;
    public final ez6 q;

    static {
        xy6 xy6Var = new xy6();
        xy6Var.a = "SinglePeriodTimeline";
        xy6Var.b = Uri.EMPTY;
        xy6Var.a();
    }

    public xva(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, yhf yhfVar, kz6 kz6Var, ez6 ez6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = yhfVar;
        kz6Var.getClass();
        this.p = kz6Var;
        this.q = ez6Var;
    }

    @Override // h2c
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // h2c
    public final e2c f(int i, e2c e2cVar, boolean z) {
        k7f.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ha haVar = ha.c;
        e2cVar.h(null, obj, 0, this.h, j, false);
        return e2cVar;
    }

    @Override // h2c
    public final int h() {
        return 1;
    }

    @Override // h2c
    public final Object l(int i) {
        k7f.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // h2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g2c m(int i, g2c g2cVar, long j) {
        long j2;
        k7f.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            g2cVar.b(g2c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return g2cVar;
        }
        j2 = j3;
        g2cVar.b(g2c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return g2cVar;
    }

    @Override // h2c
    public final int o() {
        return 1;
    }
}
