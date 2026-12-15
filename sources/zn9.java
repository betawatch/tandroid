// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class zn9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new zn9());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ao9 ao9Var = (ao9) view;
        wl0 wl0Var = (wl0) gicVar.H;
        yn9 yn9Var = (yn9) gicVar.I;
        ao9Var.a = wl0Var;
        ao9Var.F = yn9Var;
        ao9Var.c(wl0Var);
        ao9Var.h();
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ao9 ao9Var = new ao9(i, yxbVar, context);
        ao9Var.setBackground(new qp9(cyb.u0(cyb.X5, yxbVar)));
        return ao9Var;
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
