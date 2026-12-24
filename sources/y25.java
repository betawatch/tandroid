// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class y25 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new y25());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        aea aeaVar = (aea) view;
        TLRPC.Chat chat = (TLRPC.Chat) ykcVar.H;
        aeaVar.h(chat.participants_count, chat);
        aeaVar.setDivider(z);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        aea aeaVar = new aea(context, false, false, k0cVar, false);
        aeaVar.setCellBackgroundVisible(false);
        return aeaVar;
    }
}
