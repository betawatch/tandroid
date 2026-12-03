// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zk5 extends el5 {
    public final byte d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final it3 q;
    public final is5 r;
    public final is5 s;
    public final ms5 t;
    public final long u;
    public final yk5 v;
    public final is5 w;
    public final wk5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public zk5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, it3 it3Var, List list2, List list3, yk5 yk5Var, Map map, List list4, wk5 wk5Var) {
        super(str, list, z3);
        long j6;
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = it3Var;
        this.r = is5.q(list2);
        this.s = is5.q(list3);
        this.t = ms5.b(map);
        this.w = is5.q(list4);
        this.x = wk5Var;
        if (!list3.isEmpty()) {
            uk5 uk5Var = (uk5) xwe.b(list3);
            j6 = uk5Var.e + uk5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            wk5 wk5Var2 = (wk5) xwe.b(list2);
            j6 = wk5Var2.e + wk5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = yk5Var;
    }

    @Override // aj4
    public final Object a(List list) {
        return this;
    }
}
