// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class xp9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new xp9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        yp9 yp9Var = (yp9) view;
        vl0 vl0Var = (vl0) ykcVar.H;
        wp9 wp9Var = (wp9) ykcVar.I;
        yp9Var.a = vl0Var;
        yp9Var.F = wp9Var;
        yp9Var.c(vl0Var);
        yp9Var.i();
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        yp9 yp9Var = new yp9(i, k0cVar, context);
        yp9Var.setBackground(new pr9(p0c.u0(p0c.X5, k0cVar)));
        return yp9Var;
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
