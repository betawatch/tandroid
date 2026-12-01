// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zb extends edc {
    static {
        edc.h(new zb());
    }

    public static fdc i(int i, String str, String str2) {
        fdc L = fdc.L(zb.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((ac) view).a(fdcVar.k, fdcVar.m, fdcVar.n);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ac(ysbVar, context, false);
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
