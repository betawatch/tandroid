// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xs9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new xs9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((zs9) view).d((kl0) rfcVar.H, (ws9) rfcVar.I, rfcVar.s);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        zs9 zs9Var = new zs9(context, hvbVar);
        zs9Var.setBackground(new kn9(lvb.v0(lvb.d6, hvbVar)));
        return zs9Var;
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
