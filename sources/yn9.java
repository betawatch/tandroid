// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class yn9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new yn9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((zn9) view).g((xk0) hdcVar.H, (xn9) hdcVar.I);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new zn9(i, atbVar, context);
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
