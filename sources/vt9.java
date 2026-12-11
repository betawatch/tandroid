// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class vt9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new vt9());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        ((xt9) view).d((wl0) ggcVar.H, (ut9) ggcVar.I, ggcVar.s);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        xt9 xt9Var = new xt9(context, ewbVar);
        xt9Var.setBackground(new ho9(jwb.w0(jwb.d6, ewbVar)));
        return xt9Var;
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
