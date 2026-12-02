// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class vvc extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new vvc());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((wvc) view).a(hdcVar.k, hdcVar.m, hdcVar.n);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new wvc(context, atbVar);
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }

    @Override // gdc
    public final boolean g() {
        return true;
    }
}
