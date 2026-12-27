// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zp2 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new zp2());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        view.requestLayout();
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        aq2 aq2Var = new aq2(context, krdVar, (byte) 0);
        aq2Var.setIsSingleCell(true);
        aq2Var.setViewType(35);
        return aq2Var;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d;
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
