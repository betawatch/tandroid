// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w22 extends dbc {
    static {
        dbc.h(new w22());
    }

    public static ebc i(CharSequence charSequence, String str) {
        ebc K = ebc.K(w22.class);
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        x22 x22Var = (x22) view;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        x22Var.b.setText(charSequence);
        x22Var.c.setText(charSequence2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new x22(context, wqbVar);
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
