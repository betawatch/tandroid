// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zda extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new zda());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        aea aeaVar = (aea) view;
        aeaVar.setUser((TLRPC.User) ykcVar.H);
        aeaVar.c(ykcVar.e, false);
        aeaVar.setDivider(z);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new aea(context, true, false, k0cVar, false);
    }
}
