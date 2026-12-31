// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class yj9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new yj9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        zj9 zj9Var = (zj9) view;
        hm0 hm0Var = (hm0) affVar.H;
        ol9 ol9Var = (ol9) affVar.I;
        zj9Var.a = hm0Var;
        zj9Var.w = ol9Var;
        zj9Var.x = rf6.a0;
        zj9Var.c(hm0Var);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new zj9(context, wueVar);
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
