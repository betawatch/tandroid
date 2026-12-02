// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class zj9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new zj9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ak9 ak9Var = (ak9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        yj9 yj9Var = (yj9) hdcVar.I;
        ak9Var.a = xk0Var;
        ak9Var.F = yj9Var;
        ak9Var.c(xk0Var);
        ak9Var.i();
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        ak9 ak9Var = new ak9(i, atbVar, context);
        ak9Var.setBackground(new ol9(etb.v0(etb.d6, atbVar)));
        return ak9Var;
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
