// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zb extends gdc {
    static {
        gdc.h(new zb());
    }

    public static hdc i(int i, String str, String str2) {
        hdc L = hdc.L(zb.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((ac) view).a(hdcVar.k, hdcVar.m, hdcVar.n);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new ac(atbVar, context, false);
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
