// default package

import android.net.Uri;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vta extends uzb {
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
    public final lff o;
    public final tx6 p;
    public final nx6 q;

    static {
        gx6 gx6Var = new gx6();
        gx6Var.a = "SinglePeriodTimeline";
        gx6Var.b = Uri.EMPTY;
        gx6Var.a();
    }

    public vta(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, lff lffVar, tx6 tx6Var, nx6 nx6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = lffVar;
        tx6Var.getClass();
        this.p = tx6Var;
        this.q = nx6Var;
    }

    @Override // uzb
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // uzb
    public final rzb f(int i, rzb rzbVar, boolean z) {
        u4f.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ga gaVar = ga.c;
        rzbVar.h(null, obj, 0, this.h, j, false);
        return rzbVar;
    }

    @Override // uzb
    public final int h() {
        return 1;
    }

    @Override // uzb
    public final Object l(int i) {
        u4f.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // uzb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tzb m(int i, tzb tzbVar, long j) {
        long j2;
        u4f.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            tzbVar.b(tzb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return tzbVar;
        }
        j2 = j3;
        tzbVar.b(tzb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return tzbVar;
    }

    @Override // uzb
    public final int o() {
        return 1;
    }
}
