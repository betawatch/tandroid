// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w75 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new w75());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        jla jlaVar = (jla) view;
        jlaVar.setUser((TLRPC.User) lceVar.H);
        jlaVar.c(lceVar.e, false);
        jlaVar.setDivider(z);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        jla jlaVar = new jla(context, false, true, krdVar, false);
        jlaVar.setCellBackgroundVisible(false);
        return jlaVar;
    }
}
