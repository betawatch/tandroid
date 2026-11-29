// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v5a extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new v5a());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        w5a w5aVar = (w5a) view;
        w5aVar.setUser((TLRPC.User) ebcVar.H);
        w5aVar.c(ebcVar.e, false);
        w5aVar.setDivider(z);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new w5a(context, true, false, wqbVar, false);
    }
}
