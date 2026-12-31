// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wc6 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new wc6());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((xc6) view).set((zc6) affVar.H);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new xc6(context);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.H == affVar2.H;
    }
}
