// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vaa extends yef {
    static {
        yef.h(new vaa());
    }

    public static zef i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        zef M = zef.M(vaa.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        waa waaVar = (waa) view;
        CharSequence charSequence = zefVar.m;
        CharSequence charSequence2 = zefVar.n;
        CharSequence charSequence3 = zefVar.o;
        View.OnClickListener onClickListener = zefVar.E;
        CharSequence charSequence4 = zefVar.p;
        View.OnClickListener onClickListener2 = zefVar.F;
        e61 e61Var = waaVar.e;
        x76 x76Var = waaVar.b;
        x76Var.setText(lw3.m(charSequence, x76Var.getPaint().getFontMetricsInt(), false, null, 0));
        x76 x76Var2 = waaVar.c;
        x76Var2.setText(lw3.m(charSequence2, x76Var2.getPaint().getFontMetricsInt(), false, null, 0));
        e61 e61Var2 = waaVar.d;
        e61Var2.setVisibility(TextUtils.isEmpty(charSequence3) ? 8 : 0);
        e61Var2.setText(charSequence3);
        e61Var2.setOnClickListener(onClickListener);
        e61Var.setText(charSequence4);
        e61Var.setOnClickListener(onClickListener2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new waa(context, aveVar);
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
