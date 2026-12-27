// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v75 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new v75());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        jka jkaVar = (jka) view;
        jkaVar.setUser((TLRPC.User) zaeVar.H);
        jkaVar.c(zaeVar.e, false);
        jkaVar.setDivider(z);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        jka jkaVar = new jka(context, false, true, bqdVar, false);
        jkaVar.setCellBackgroundVisible(false);
        return jkaVar;
    }
}
