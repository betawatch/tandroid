// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y15 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new y15());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        cba cbaVar = (cba) view;
        cbaVar.setUser((TLRPC.User) sgcVar.H);
        cbaVar.c(sgcVar.e, false);
        cbaVar.setDivider(z);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        cba cbaVar = new cba(context, false, true, iwbVar, false);
        cbaVar.setCellBackgroundVisible(false);
        return cbaVar;
    }
}
