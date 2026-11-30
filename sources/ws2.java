// default package

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ws2 extends es2 {
    public int d;
    public fr e;
    public TimeUnit f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [vs2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [es2, ws2] */
    public final xs2 u(ss2 ss2Var) {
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
            frVar = new LongSupplier(j2) { // from class: vs2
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
        xs2 xs2Var = new xs2(s, frVar, this.f, this.a);
        q(ss2Var, xs2Var);
        return xs2Var;
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
