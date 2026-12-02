// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class wm7 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new wm7());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        xm7 xm7Var = (xm7) view;
        xm7Var.a(hdcVar.d, hdcVar.A, (ddb) hdcVar.H);
        xm7Var.b(hdcVar.e, false);
        boolean z2 = hdcVar.f;
        if (xm7Var.h != z2) {
            xm7Var.h = z2;
            xm7Var.G.a(z2);
            xm7Var.invalidate();
        }
        xm7Var.setOnCheckboxClick(hdcVar.E);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new xm7(context, atbVar);
    }
}
