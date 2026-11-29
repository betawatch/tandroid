// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yb extends dbc {
    static {
        dbc.h(new yb());
    }

    public static ebc i(int i, int i2, CharSequence charSequence, String str) {
        ebc K = ebc.K(yb.class);
        K.d = i;
        K.A = i2;
        K.k = R.drawable.filled_earn_stars;
        K.m = charSequence;
        K.n = str;
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ((zb) view).a(ebcVar.A, ebcVar.k, ebcVar.m, ebcVar.n);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new zb(context, wqbVar);
    }
}
