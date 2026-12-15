// default package

import android.net.Uri;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yva extends j2c {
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
    public final aif o;
    public final lz6 p;
    public final fz6 q;

    static {
        yy6 yy6Var = new yy6();
        yy6Var.a = "SinglePeriodTimeline";
        yy6Var.b = Uri.EMPTY;
        yy6Var.a();
    }

    public yva(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, aif aifVar, lz6 lz6Var, fz6 fz6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = aifVar;
        lz6Var.getClass();
        this.p = lz6Var;
        this.q = fz6Var;
    }

    @Override // j2c
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // j2c
    public final g2c f(int i, g2c g2cVar, boolean z) {
        m7f.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ha haVar = ha.c;
        g2cVar.h(null, obj, 0, this.h, j, false);
        return g2cVar;
    }

    @Override // j2c
    public final int h() {
        return 1;
    }

    @Override // j2c
    public final Object l(int i) {
        m7f.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // j2c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i2c m(int i, i2c i2cVar, long j) {
        long j2;
        m7f.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            i2cVar.b(i2c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return i2cVar;
        }
        j2 = j3;
        i2cVar.b(i2c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return i2cVar;
    }

    @Override // j2c
    public final int o() {
        return 1;
    }
}
