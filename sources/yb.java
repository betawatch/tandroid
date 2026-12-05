// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yb extends qfc {
    static {
        qfc.h(new yb());
    }

    public static rfc i(int i, int i2, CharSequence charSequence, String str) {
        rfc L = rfc.L(yb.class);
        L.d = i;
        L.A = i2;
        L.k = R.drawable.filled_earn_stars;
        L.m = charSequence;
        L.n = str;
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ((zb) view).a(rfcVar.A, rfcVar.k, rfcVar.m, rfcVar.n);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new zb(context, hvbVar);
    }
}
