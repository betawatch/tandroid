// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xb extends gdc {
    static {
        gdc.h(new xb());
    }

    public static hdc i(int i, int i2, CharSequence charSequence, String str) {
        hdc L = hdc.L(xb.class);
        L.d = i;
        L.A = i2;
        L.k = R.drawable.filled_earn_stars;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((yb) view).a(hdcVar.A, hdcVar.k, hdcVar.m, hdcVar.n);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new yb(context, atbVar);
    }
}
