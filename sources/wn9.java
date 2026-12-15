// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class wn9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new wn9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        xn9 xn9Var = (xn9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        vn9 vn9Var = (vn9) zhcVar.I;
        xn9Var.a = wl0Var;
        xn9Var.F = vn9Var;
        xn9Var.c(wl0Var);
        xn9Var.h();
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        xn9 xn9Var = new xn9(i, rxbVar, context);
        xn9Var.setBackground(new mp9(vxb.u0(vxb.X5, rxbVar)));
        return xn9Var;
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
