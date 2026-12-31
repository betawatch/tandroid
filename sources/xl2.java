// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class xl2 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new xl2());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        view.requestLayout();
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        yl2 yl2Var = new yl2(context, wueVar, (byte) 0);
        yl2Var.setIsSingleCell(true);
        yl2Var.setViewType(35);
        return yl2Var;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
