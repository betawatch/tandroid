// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class xn7 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new xn7());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        yn7 yn7Var = (yn7) view;
        yn7Var.a(rfcVar.d, rfcVar.A, (lfb) rfcVar.H);
        yn7Var.b(rfcVar.e, false);
        boolean z2 = rfcVar.f;
        if (yn7Var.h != z2) {
            yn7Var.h = z2;
            yn7Var.G.a(z2);
            yn7Var.invalidate();
        }
        yn7Var.setOnCheckboxClick(rfcVar.E);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new yn7(context, hvbVar);
    }
}
