// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class zt9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new zt9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((au9) view).g((vl0) ykcVar.H, (ns9) ykcVar.I);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new au9(context, k0cVar);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
