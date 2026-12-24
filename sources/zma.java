// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zma extends xkc {
    static {
        xkc.h(new zma());
    }

    public static ykc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        ykc M = ykc.M(zma.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        ana anaVar = (ana) view;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        CharSequence charSequence3 = ykcVar.o;
        View.OnClickListener onClickListener = ykcVar.E;
        CharSequence charSequence4 = ykcVar.p;
        View.OnClickListener onClickListener2 = ykcVar.F;
        l61 l61Var = anaVar.e;
        ud6 ud6Var = anaVar.b;
        ud6Var.setText(sy3.m(charSequence, ud6Var.getPaint().getFontMetricsInt(), false, null, 0));
        ud6 ud6Var2 = anaVar.c;
        ud6Var2.setText(sy3.m(charSequence2, ud6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        l61 l61Var2 = anaVar.d;
        l61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        l61Var2.setText(charSequence3);
        l61Var2.setOnClickListener(onClickListener);
        l61Var.setText(charSequence4);
        l61Var.setOnClickListener(onClickListener2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new ana(context, k0cVar);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
