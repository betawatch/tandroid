// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xm2 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new xm2());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        view.requestLayout();
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        ym2 ym2Var = new ym2(context, wqbVar, (byte) 0);
        ym2Var.setIsSingleCell(true);
        ym2Var.setViewType(35);
        return ym2Var;
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d;
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
