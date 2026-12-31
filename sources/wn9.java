// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wn9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new wn9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        xn9 xn9Var = (xn9) view;
        xn9Var.set((trc) affVar.H);
        xn9Var.setTranslationLoading(affVar.e);
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d && affVar.H == affVar2.H && affVar.e == affVar2.e;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        xn9 xn9Var = new xn9(i, wueVar, context);
        xn9Var.setPadding(pm.M(20.0f), 0, pm.M(20.0f), pm.M(16.0f));
        return xn9Var;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }
}
