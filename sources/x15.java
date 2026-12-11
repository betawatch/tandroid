// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x15 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new x15());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        vaa vaaVar = (vaa) view;
        TLRPC.Chat chat = (TLRPC.Chat) ggcVar.H;
        vaaVar.h(chat.participants_count, chat);
        vaaVar.setDivider(z);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        vaa vaaVar = new vaa(context, false, false, ewbVar, false);
        vaaVar.setCellBackgroundVisible(false);
        return vaaVar;
    }
}
