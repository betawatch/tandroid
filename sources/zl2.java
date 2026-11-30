// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class zl2 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new zl2());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        view.requestLayout();
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        am2 am2Var = new am2(context, kqbVar, (byte) 0);
        am2Var.setIsSingleCell(true);
        am2Var.setViewType(35);
        return am2Var;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d;
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
