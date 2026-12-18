// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class yv2 extends rv2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final zv2 v(fw2 fw2Var) {
        IntSupplier b7aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            b7aVar = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            b7aVar = new b7a(this.d);
        }
        zv2 zv2Var = new zv2(s(), b7aVar, this.f, this.g, this.h, this.a);
        q(fw2Var, zv2Var);
        return zv2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            nn6.k(y40.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
