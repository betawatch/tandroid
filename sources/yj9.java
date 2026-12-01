// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class yj9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new yj9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        zj9 zj9Var = (zj9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        xj9 xj9Var = (xj9) fdcVar.I;
        zj9Var.a = xk0Var;
        zj9Var.F = xj9Var;
        zj9Var.c(xk0Var);
        zj9Var.i();
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        zj9 zj9Var = new zj9(i, ysbVar, context);
        zj9Var.setBackground(new nl9(ctb.v0(ctb.d6, ysbVar)));
        return zj9Var;
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
