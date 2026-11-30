// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class xs2 extends fs2 {
    public int d;
    public fr e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [ws2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [fs2, xs2] */
    public final ys2 u(ts2 ts2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        fr frVar = this.e;
        if (frVar == null) {
            final long j2 = this.d;
            frVar = new LongSupplier(j2) { // from class: ws2
                public final /* synthetic */ int a;

                {
                    this.a = (int) j2;
                }

                @Override // java.util.function.LongSupplier
                public final long getAsLong() {
                    return this.a;
                }
            };
        }
        ys2 ys2Var = new ys2(s, frVar, this.f, this.a);
        q(ts2Var, ys2Var);
        return ys2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
