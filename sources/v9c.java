// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v9c extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new v9c());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        w9c w9cVar = (w9c) view;
        boolean z2 = false;
        if (sgcVar.s) {
            w9cVar.e();
        } else {
            Object obj = sgcVar.H;
            if (obj == null) {
                if (sgcVar.C == -2) {
                    w9cVar.b(sgcVar.r, sgcVar.e);
                } else {
                    w9cVar.c((sgcVar.z & 1) != 0, sgcVar.r, sgcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (sgcVar.J) {
                    w9cVar.a(sgcVar.y, (TLRPC.TL_forumTopic) obj, sgcVar.e);
                } else {
                    w9cVar.f((TLRPC.TL_forumTopic) obj, sgcVar.e);
                }
            }
        }
        if (gicVar != null && gicVar.l3 && w9cVar.F) {
            z2 = true;
        }
        w9cVar.setReorder(z2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new w9c(i, iwbVar, context);
    }
}
