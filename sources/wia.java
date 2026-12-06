// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wia extends xfc {
    static {
        xfc.h(new wia());
    }

    public static yfc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        yfc L = yfc.L(wia.class);
        L.m = str;
        L.n = charSequence;
        L.o = str2;
        L.E = onClickListener;
        L.p = charSequence2;
        L.F = onClickListener2;
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        xia xiaVar = (xia) view;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        CharSequence charSequence3 = yfcVar.o;
        View.OnClickListener onClickListener = yfcVar.E;
        CharSequence charSequence4 = yfcVar.p;
        View.OnClickListener onClickListener2 = yfcVar.F;
        g61 g61Var = xiaVar.e;
        db6 db6Var = xiaVar.b;
        db6Var.setText(yx3.m(charSequence, db6Var.getPaint().getFontMetricsInt(), false, null, 0));
        db6 db6Var2 = xiaVar.c;
        db6Var2.setText(yx3.m(charSequence2, db6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        g61 g61Var2 = xiaVar.d;
        g61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        g61Var2.setText(charSequence3);
        g61Var2.setOnClickListener(onClickListener);
        g61Var.setText(charSequence4);
        g61Var.setOnClickListener(onClickListener2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new xia(context, nvbVar);
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
