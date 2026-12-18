// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x65 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new x65());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        yja yjaVar = (yja) view;
        yjaVar.setUser((TLRPC.User) zqcVar.H);
        CharSequence charSequence = zqcVar.n;
        if (charSequence != null) {
            yjaVar.setSubtitle(charSequence);
            yjaVar.setSubtitleColorKey(j6c.l5);
        }
        yjaVar.setOptions(zqcVar.E);
        yjaVar.setDivider(z);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        yja yjaVar = new yja(context, false, false, f6cVar, false);
        yjaVar.setCellBackgroundVisible(false);
        return yjaVar;
    }
}
