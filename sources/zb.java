// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
