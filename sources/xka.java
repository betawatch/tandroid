// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xka extends fic {
    static {
        fic.h(new xka());
    }

    public static gic i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        gic M = gic.M(xka.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        yka ykaVar = (yka) view;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        CharSequence charSequence3 = gicVar.o;
        View.OnClickListener onClickListener = gicVar.E;
        CharSequence charSequence4 = gicVar.p;
        View.OnClickListener onClickListener2 = gicVar.F;
        o61 o61Var = ykaVar.e;
        fd6 fd6Var = ykaVar.b;
        fd6Var.setText(qy3.m(charSequence, fd6Var.getPaint().getFontMetricsInt(), false, null, 0));
        fd6 fd6Var2 = ykaVar.c;
        fd6Var2.setText(qy3.m(charSequence2, fd6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        o61 o61Var2 = ykaVar.d;
        o61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        o61Var2.setText(charSequence3);
        o61Var2.setOnClickListener(onClickListener);
        o61Var.setText(charSequence4);
        o61Var.setOnClickListener(onClickListener2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new yka(context, yxbVar);
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
