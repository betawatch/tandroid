// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vma extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new vma());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ((wma) view).set(ykcVar.A);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.A == ykcVar2.A;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new wma(context, k0cVar);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }
}
