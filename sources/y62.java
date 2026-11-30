// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y62 extends f76 {
    public final /* synthetic */ v22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y62(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override // f76
    public final int k(int i, View view) {
        int i2;
        h72 h72Var = (h72) this.r.V;
        if (h72Var.W0) {
            i = -1;
        }
        int k = super.k(i, view);
        if (h72Var.W0) {
            k += hl.M(160.0f);
        }
        if (!h72Var.W0) {
            k = jl9.f(7.0f, h72Var.S0 - hl.m, k);
        }
        if (h72Var.W0 && k == 0 && (i2 = h72Var.X0) >= 0) {
            h72Var.k0(i2);
            h72Var.X0 = -1;
        }
        h72Var.W0 = false;
        return k;
    }

    @Override // f76
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
