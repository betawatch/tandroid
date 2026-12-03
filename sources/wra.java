// default package

import android.net.Uri;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wra extends xxb {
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
    public final rdf o;
    public final cx6 p;
    public final ww6 q;

    static {
        pw6 pw6Var = new pw6();
        pw6Var.a = "SinglePeriodTimeline";
        pw6Var.b = Uri.EMPTY;
        pw6Var.a();
    }

    public wra(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, rdf rdfVar, cx6 cx6Var, ww6 ww6Var) {
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = rdfVar;
        cx6Var.getClass();
        this.p = cx6Var;
        this.q = ww6Var;
    }

    @Override // xxb
    public final int b(Object obj) {
        return r != obj ? -1 : 0;
    }

    @Override // xxb
    public final uxb f(int i, uxb uxbVar, boolean z) {
        w2f.j(i, 1);
        Object obj = z ? r : null;
        long j = -this.j;
        ea eaVar = ea.c;
        uxbVar.h(null, obj, 0, this.h, j, false);
        return uxbVar;
    }

    @Override // xxb
    public final int h() {
        return 1;
    }

    @Override // xxb
    public final Object l(int i) {
        w2f.j(i, 1);
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if (r1 > r3) goto L12;
     */
    @Override // xxb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wxb m(int i, wxb wxbVar, long j) {
        long j2;
        w2f.j(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (z && !this.n && j != 0) {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            wxbVar.b(wxb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
            return wxbVar;
        }
        j2 = j3;
        wxbVar.b(wxb.p, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
        return wxbVar;
    }

    @Override // xxb
    public final int o() {
        return 1;
    }
}
