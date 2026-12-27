// default package

import java.util.function.LongSupplier;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vw2 extends lw2 {
    public long d;
    public long e;
    public long f;

    public final ww2 u(zw2 zw2Var) {
        long j = this.d;
        r(j >= this.e && j <= this.f, Long.valueOf(j));
        final long j2 = this.d;
        ww2 ww2Var = new ww2(s(), new LongSupplier() { // from class: uw2
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(zw2Var, ww2Var);
        return ww2Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
