// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yka extends hic {
    static {
        hic.h(new yka());
    }

    public static iic i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        iic M = iic.M(yka.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        zka zkaVar = (zka) view;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        CharSequence charSequence3 = iicVar.o;
        View.OnClickListener onClickListener = iicVar.E;
        CharSequence charSequence4 = iicVar.p;
        View.OnClickListener onClickListener2 = iicVar.F;
        o61 o61Var = zkaVar.e;
        gd6 gd6Var = zkaVar.b;
        gd6Var.setText(ry3.m(charSequence, gd6Var.getPaint().getFontMetricsInt(), false, null, 0));
        gd6 gd6Var2 = zkaVar.c;
        gd6Var2.setText(ry3.m(charSequence2, gd6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o61 o61Var2 = zkaVar.d;
        o61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        o61Var2.setText(charSequence3);
        o61Var2.setOnClickListener(onClickListener);
        o61Var.setText(charSequence4);
        o61Var.setOnClickListener(onClickListener2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new zka(context, aybVar);
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
