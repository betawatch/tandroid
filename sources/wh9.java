// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class wh9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new wh9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        xh9 xh9Var = (xh9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        vh9 vh9Var = (vh9) ebcVar.I;
        xh9Var.a = ml0Var;
        xh9Var.F = vh9Var;
        xh9Var.c(ml0Var);
        xh9Var.i();
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        xh9 xh9Var = new xh9(i, wqbVar, context);
        xh9Var.setBackground(new nj9(brb.v0(brb.d6, wqbVar)));
        return xh9Var;
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
