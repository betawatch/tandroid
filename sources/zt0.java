// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zt0 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new zt0());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        au0 au0Var = (au0) view;
        d9e d9eVar = (d9e) lceVar.H;
        au0Var.a.setText(d9eVar.b);
        au0Var.b.setText(d9eVar.c);
        if (au0Var.c != z) {
            au0Var.invalidate();
        }
        au0Var.c = z;
        au0Var.setWillNotDraw(!z);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new au0(context);
    }
}
