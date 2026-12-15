// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class xp7 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new xp7());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        yp7 yp7Var = (yp7) view;
        yp7Var.a(iicVar.d, iicVar.A, (gib) iicVar.H);
        yp7Var.b(iicVar.e, false);
        boolean z2 = iicVar.f;
        if (yp7Var.h != z2) {
            yp7Var.h = z2;
            yp7Var.G.a(z2);
            yp7Var.invalidate();
        }
        yp7Var.setOnCheckboxClick(iicVar.E);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new yp7(context, aybVar);
    }
}
