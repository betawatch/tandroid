// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z62 extends m86 {
    public final /* synthetic */ u22 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z62(u22 u22Var, Context context) {
        super(context);
        this.r = u22Var;
    }

    @Override // m86
    public final int k(int i, View view) {
        int i2;
        i72 i72Var = (i72) this.r.V;
        if (i72Var.k1) {
            i = -1;
        }
        int k = super.k(i, view);
        if (i72Var.k1) {
            k += pm.M(160.0f);
        }
        if (!i72Var.k1) {
            k = dd8.e(7.0f, i72Var.g1 - i72Var.d.W.c, k);
        }
        if (i72Var.k1 && k == 0 && (i2 = i72Var.l1) >= 0) {
            i72Var.y0(i2);
            i72Var.l1 = -1;
        }
        i72Var.k1 = false;
        return k;
    }

    @Override // m86
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
