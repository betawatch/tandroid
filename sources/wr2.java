// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class wr2 extends mr2 {
    public long d;
    public long e;
    public long f;

    public final xr2 u(qg2 qg2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        xr2 xr2Var = new xr2(s(), new LongSupplier() { // from class: vr2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(qg2Var, xr2Var);
        return xr2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
