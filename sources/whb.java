// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class whb extends hic {
    public static final /* synthetic */ int c = 0;
    public it2 b;

    static {
        hic.h(new whb());
    }

    @Override // hic
    public final void a(eg9 eg9Var, View view, iic iicVar) {
        ((usa) view).l(iicVar != null && iicVar.h, false);
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        usa usaVar = (usa) view;
        usaVar.k(iicVar.w, (bb7) iicVar.H, false);
        usaVar.i(iicVar.e, false);
        usaVar.l(iicVar.h, false);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        if (this.b == null) {
            this.b = new it2(context, aybVar);
        }
        usa usaVar = new usa(context, this.b, i);
        usaVar.x0 = true;
        usaVar.e0 = true;
        return usaVar;
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.r == iicVar2.r && iicVar.e == iicVar2.e && iicVar.C == iicVar2.C;
    }
}
