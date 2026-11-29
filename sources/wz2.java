// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wz2 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new wz2());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        n5a n5aVar = (n5a) view;
        n5aVar.w = (TLRPC.TL_help_country) ebcVar.H;
        n5aVar.f();
        n5aVar.setDivider(z);
        n5aVar.c(ebcVar.e, false);
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.I(ebcVar2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        n5a n5aVar = new n5a(context, wqbVar);
        n5aVar.setBackground(null);
        return n5aVar;
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.J(ebcVar2);
    }
}
