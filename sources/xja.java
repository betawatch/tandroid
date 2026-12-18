// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xja extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new xja());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        yja yjaVar = (yja) view;
        yjaVar.setUser((TLRPC.User) zqcVar.H);
        yjaVar.c(zqcVar.e, false);
        yjaVar.setDivider(z);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new yja(context, true, false, f6cVar, false);
    }
}
