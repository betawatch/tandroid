// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x03 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new x03());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        taa taaVar = (taa) view;
        taaVar.w = (TLRPC.TL_help_country) sgcVar.H;
        taaVar.f();
        taaVar.setDivider(z);
        taaVar.c(sgcVar.e, false);
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.J(sgcVar2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        taa taaVar = new taa(context, iwbVar);
        taaVar.setBackground(null);
        return taaVar;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.K(sgcVar2);
    }
}
