// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wia extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new wia());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        Object obj = rfcVar.H;
        if (obj instanceof wy8) {
            wy8 wy8Var = (wy8) obj;
            ((yia) view).b(rfcVar.m, wy8Var.d, wy8Var.e, z);
        } else if (obj instanceof xg7) {
            ((yia) view).a(rfcVar.m, ((xg7) obj).b, true, z);
        }
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new yia(context);
    }
}
