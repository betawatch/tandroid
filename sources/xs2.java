// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class xs2 extends is2 {
    public int d;
    public ts e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [ws2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [is2, xs2] */
    public final ys2 u(oh2 oh2Var) {
        if (this.e == null) {
            long j = this.d;
            r(j >= 0 && j <= Long.MAX_VALUE, Long.valueOf(j));
        }
        if (this.f == null) {
            throw new IllegalStateException("ConfigTime " + s() + " without a unit");
        }
        String s = s();
        ts tsVar = this.e;
        if (tsVar == null) {
            final long j2 = this.d;
            tsVar = new LongSupplier(j2) { // from class: ws2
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
        ys2 ys2Var = new ys2(s, tsVar, this.f, this.a);
        q(oh2Var, ys2Var);
        return ys2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
