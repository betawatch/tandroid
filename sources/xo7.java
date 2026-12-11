// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class xo7 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new xo7());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        yo7 yo7Var = (yo7) view;
        yo7Var.a(ggcVar.d, ggcVar.A, (kgb) ggcVar.H);
        yo7Var.b(ggcVar.e, false);
        boolean z2 = ggcVar.f;
        if (yo7Var.h != z2) {
            yo7Var.h = z2;
            yo7Var.G.a(z2);
            yo7Var.invalidate();
        }
        yo7Var.setOnCheckboxClick(ggcVar.E);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new yo7(context, ewbVar);
    }
}
