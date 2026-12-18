// default package

import android.net.Uri;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w3b extends uac {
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
    public final ipf o;
    public final g57 p;
    public final a57 q;

    static {
        t47 t47Var = new t47();
        t47Var.b = "SinglePeriodTimeline";
        t47Var.e = Uri.EMPTY;
        t47Var.a();
    }

    public w3b(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, ipf ipfVar, g57 g57Var, a57 a57Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = ipfVar;
        g57Var.getClass();
        this.p = g57Var;
        this.q = a57Var;
    }

    @Override // uac
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // uac
    public final rac f(int i, rac racVar, boolean z) {
        nif.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ha haVar = ha.c;
        racVar.h(null, obj, 0, this.h, j, false);
        return racVar;
    }

    @Override // uac
    public final int h() {
        return 1;
    }

    @Override // uac
    public final Object l(int i) {
        nif.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // uac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tac m(int i, tac tacVar, long j) {
        long j2;
        nif.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            tacVar.b(tac.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return tacVar;
        }
        j2 = j3;
        tacVar.b(tac.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return tacVar;
    }

    @Override // uac
    public final int o() {
        return 1;
    }
}
