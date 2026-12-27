// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zw9 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new zw9());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ax9 ax9Var = (ax9) view;
        jn0 jn0Var = (jn0) lceVar.H;
        ty9 ty9Var = (ty9) lceVar.I;
        ax9Var.a = jn0Var;
        ax9Var.w = ty9Var;
        ax9Var.x = qo6.a0;
        ax9Var.c(jn0Var);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ax9(context, krdVar);
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
