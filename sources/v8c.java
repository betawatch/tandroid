// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v8c extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new v8c());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        w8c w8cVar = (w8c) view;
        boolean z2 = false;
        if (rfcVar.s) {
            w8cVar.e();
        } else {
            Object obj = rfcVar.H;
            if (obj == null) {
                if (rfcVar.C == -2) {
                    w8cVar.b(rfcVar.r, rfcVar.e);
                } else {
                    w8cVar.c((rfcVar.z & 1) != 0, rfcVar.r, rfcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (rfcVar.J) {
                    w8cVar.a(rfcVar.y, (TLRPC.TL_forumTopic) obj, rfcVar.e);
                } else {
                    w8cVar.f((TLRPC.TL_forumTopic) obj, rfcVar.e);
                }
            }
        }
        if (fhcVar != null && fhcVar.k3 && w8cVar.F) {
            z2 = true;
        }
        w8cVar.setReorder(z2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new w8c(i, hvbVar, context);
    }
}
