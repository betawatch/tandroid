// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class zp7 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new zp7());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        aq7 aq7Var = (aq7) view;
        aq7Var.a(kicVar.d, kicVar.A, (iib) kicVar.H);
        aq7Var.b(kicVar.e, false);
        boolean z2 = kicVar.f;
        if (aq7Var.h != z2) {
            aq7Var.h = z2;
            aq7Var.G.a(z2);
            aq7Var.invalidate();
        }
        aq7Var.setOnCheckboxClick(kicVar.E);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new aq7(context, cybVar);
    }
}
