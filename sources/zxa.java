// default package

import android.net.Uri;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zxa extends y4c {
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
    public final klf o;
    public final p07 p;
    public final j07 q;

    static {
        c07 c07Var = new c07();
        c07Var.a = "SinglePeriodTimeline";
        c07Var.b = Uri.EMPTY;
        c07Var.a();
    }

    public zxa(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, klf klfVar, p07 p07Var, j07 j07Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = klfVar;
        p07Var.getClass();
        this.p = p07Var;
        this.q = j07Var;
    }

    @Override // y4c
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // y4c
    public final v4c f(int i, v4c v4cVar, boolean z) {
        uaf.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ha haVar = ha.c;
        v4cVar.h(null, obj, 0, this.h, j, false);
        return v4cVar;
    }

    @Override // y4c
    public final int h() {
        return 1;
    }

    @Override // y4c
    public final Object l(int i) {
        uaf.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // y4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final x4c m(int i, x4c x4cVar, long j) {
        long j2;
        uaf.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            x4cVar.b(x4c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return x4cVar;
        }
        j2 = j3;
        x4cVar.b(x4c.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return x4cVar;
    }

    @Override // y4c
    public final int o() {
        return 1;
    }
}
