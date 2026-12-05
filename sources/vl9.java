// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class vl9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new vl9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        wl9 wl9Var = (wl9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        ul9 ul9Var = (ul9) rfcVar.I;
        wl9Var.a = kl0Var;
        wl9Var.F = ul9Var;
        wl9Var.c(kl0Var);
        wl9Var.h();
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        wl9 wl9Var = new wl9(i, hvbVar, context);
        wl9Var.setBackground(new kn9(lvb.v0(lvb.d6, hvbVar)));
        return wl9Var;
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
