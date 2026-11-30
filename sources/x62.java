// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x62 extends b66 {
    public final /* synthetic */ v22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x62(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override // b66
    public final int k(int i, View view) {
        int i2;
        g72 g72Var = (g72) this.r.V;
        if (g72Var.W0) {
            i = -1;
        }
        int k = super.k(i, view);
        if (g72Var.W0) {
            k += gl.M(160.0f);
        }
        if (!g72Var.W0) {
            k = ck9.f(7.0f, g72Var.S0 - gl.m, k);
        }
        if (g72Var.W0 && k == 0 && (i2 = g72Var.X0) >= 0) {
            g72Var.j0(i2);
            g72Var.X0 = -1;
        }
        g72Var.W0 = false;
        return k;
    }

    @Override // b66
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
