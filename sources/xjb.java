// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xjb extends xkc {
    public static final /* synthetic */ int c = 0;
    public gt2 b;

    static {
        xkc.h(new xjb());
    }

    @Override // xkc
    public final void a(bi9 bi9Var, View view, ykc ykcVar) {
        ((nua) view).l(ykcVar != null && ykcVar.h, false);
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        nua nuaVar = (nua) view;
        nuaVar.k(ykcVar.w, (fc7) ykcVar.H, false);
        nuaVar.j(ykcVar.e, false);
        nuaVar.l(ykcVar.h, false);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        if (this.b == null) {
            this.b = new gt2(context, k0cVar);
        }
        nua nuaVar = new nua(context, this.b, i);
        nuaVar.x0 = true;
        nuaVar.e0 = true;
        return nuaVar;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.r == ykcVar2.r && ykcVar.e == ykcVar2.e && ykcVar.C == ykcVar2.C;
    }
}
