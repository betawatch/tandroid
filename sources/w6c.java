// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w6c extends dbc {
    static {
        dbc.h(new w6c());
    }

    public static ebc i(int i, String str, String str2, String str3, u6c u6cVar) {
        return j(i, str, str2, str3, u6cVar, false, null, null);
    }

    public static ebc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        ebc K = ebc.K(w6c.class);
        K.d = i;
        K.m = str;
        K.n = str2;
        K.o = str3;
        K.E = onClickListener;
        K.e = z;
        K.F = onClickListener2;
        K.H = b0Var;
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        x6c x6cVar = (x6c) view;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        CharSequence charSequence3 = ebcVar.o;
        View.OnClickListener onClickListener = ebcVar.E;
        boolean z2 = ebcVar.e;
        View.OnClickListener onClickListener2 = ebcVar.F;
        Object obj = ebcVar.H;
        View.OnClickListener onClickListener3 = obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null;
        LinearLayout linearLayout = x6cVar.r;
        LinearLayout linearLayout2 = x6cVar.h;
        LinearLayout linearLayout3 = x6cVar.b;
        x6cVar.c.setText(charSequence);
        x6cVar.d.setText(charSequence2);
        x6cVar.e.setText(charSequence3);
        x6cVar.f.setVisibility(onClickListener != null ? 0 : 8);
        linearLayout3.setOnClickListener(onClickListener);
        linearLayout3.setClickable(onClickListener != null);
        x6cVar.n.a(z2, false);
        linearLayout2.setVisibility(onClickListener2 != null ? 0 : 8);
        linearLayout2.setOnClickListener(onClickListener2);
        linearLayout.setVisibility(onClickListener3 != null ? 0 : 8);
        linearLayout.setOnClickListener(new jmb((Object) x6cVar, (Object) onClickListener3, (byte) 4));
        x6cVar.updateColors();
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return TextUtils.equals(ebcVar.m, ebcVar2.m) && TextUtils.equals(ebcVar.n, ebcVar2.n) && TextUtils.equals(ebcVar.o, ebcVar2.o) && ebcVar.F == ebcVar2.F;
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new x6c(context, wqbVar);
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d;
    }

    @Override // dbc
    public final boolean f() {
        return false;
    }
}
