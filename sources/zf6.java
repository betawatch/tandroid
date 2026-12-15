// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class zf6 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new zf6());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        ((ag6) view).set((fg6) gicVar.H);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        ag6 ag6Var = new ag6(i, context, false);
        ag6Var.setLayoutParams(new qg9(-2, -2));
        return ag6Var;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.H == gicVar2.H;
    }
}
