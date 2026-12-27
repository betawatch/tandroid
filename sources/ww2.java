// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ww2 extends mw2 {
    public long d;
    public long e;
    public long f;

    public final xw2 u(ax2 ax2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        xw2 xw2Var = new xw2(s(), new LongSupplier() { // from class: vw2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ax2Var, xw2Var);
        return xw2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
