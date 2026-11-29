// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class va4 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new va4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ya4 ya4Var = (ya4) view;
        ya4Var.P = z;
        ya4Var.setHost(sccVar instanceof wa4 ? (wa4) sccVar : null);
        ya4Var.o(false, 0.0f);
        ya4Var.setScrimHidden(false);
        ya4Var.m((s67) ebcVar.H, (ArrayList) ebcVar.I);
        ya4Var.invalidate();
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.H == ebcVar2.H && Objects.equals(ebcVar.I, ebcVar2.I) && ebcVar.j == ebcVar2.j;
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ya4(i, wqbVar, context);
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d && ebcVar.C == ebcVar2.C;
    }
}
