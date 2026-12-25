// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zw2 extends sw2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final ax2 v(gx2 gx2Var) {
        IntSupplier p7aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            p7aVar = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            p7aVar = new p7a(this.d);
        }
        ax2 ax2Var = new ax2(s(), p7aVar, this.f, this.g, this.h, this.a);
        q(gx2Var, ax2Var);
        return ax2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            to6.k(y50.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
