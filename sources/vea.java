// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vea extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new vea());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        Object obj = ebcVar.H;
        if (obj instanceof tu8) {
            tu8 tu8Var = (tu8) obj;
            ((xea) view).b(ebcVar.m, tu8Var.d, tu8Var.e, z);
        } else if (obj instanceof le7) {
            ((xea) view).a(ebcVar.m, ((le7) obj).b, true, z);
        }
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new xea(context);
    }
}
