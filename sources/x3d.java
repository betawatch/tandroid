// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class x3d extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new x3d());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        y3d y3dVar = (y3d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) sgcVar.H;
        y3dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                y3dVar.b.q(ws5.p(q6d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            y3dVar.c.setText(tonconnectsession.manifest.name);
            y3dVar.d.setText(bm.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new y3d(context, iwbVar);
    }
}
