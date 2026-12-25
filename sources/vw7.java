// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class vw7 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new vw7());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ww7 ww7Var = (ww7) view;
        ww7Var.a(yrcVar.d, yrcVar.A, (crb) yrcVar.H);
        ww7Var.b(yrcVar.e, false);
        boolean z2 = yrcVar.f;
        if (ww7Var.h != z2) {
            ww7Var.h = z2;
            ww7Var.J.a(z2);
            ww7Var.invalidate();
        }
        ww7Var.setOnCheckboxClick(yrcVar.E);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ww7(context, z6cVar);
    }
}
