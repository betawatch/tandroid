// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xb extends edc {
    static {
        edc.h(new xb());
    }

    public static fdc i(int i, int i2, CharSequence charSequence, String str) {
        fdc L = fdc.L(xb.class);
        L.d = i;
        L.A = i2;
        L.k = R.drawable.filled_earn_stars;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ((yb) view).a(fdcVar.A, fdcVar.k, fdcVar.m, fdcVar.n);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new yb(context, ysbVar);
    }
}
