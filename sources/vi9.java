// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class vi9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new vi9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        wi9 wi9Var = (wi9) view;
        mk0 mk0Var = (mk0) accVar.H;
        ui9 ui9Var = (ui9) accVar.I;
        wi9Var.a = mk0Var;
        wi9Var.F = ui9Var;
        wi9Var.c(mk0Var);
        wi9Var.i();
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        wi9 wi9Var = new wi9(i, trbVar, context);
        wi9Var.setBackground(new kk9(xrb.v0(xrb.d6, trbVar)));
        return wi9Var;
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
