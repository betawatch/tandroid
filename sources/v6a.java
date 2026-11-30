// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v6a extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new v6a());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        w6a w6aVar = (w6a) view;
        w6aVar.setUser((TLRPC.User) accVar.H);
        w6aVar.c(accVar.e, false);
        w6aVar.setDivider(z);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new w6a(context, true, false, trbVar, false);
    }
}
