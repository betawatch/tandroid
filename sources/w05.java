// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w05 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new w05());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        haa haaVar = (haa) view;
        uo2 uo2Var = yfcVar.l;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        haaVar.x.setVisibility(8);
        haaVar.I = null;
        haaVar.J = null;
        gf0 gf0Var = haaVar.c;
        gf0Var.setRoundRadius(ul.M(20.0f));
        gf0Var.setImageDrawable(uo2Var);
        ig0 ig0Var = haaVar.d;
        ig0Var.k(charSequence);
        boolean[] zArr = haaVar.s;
        zArr[0] = false;
        haaVar.setSubtitle(charSequence2);
        qwb.W(haaVar.e, zArr[0] ? svb.n5 : svb.r5, haaVar.a);
        ii2 ii2Var = haaVar.w;
        if (ii2Var != null) {
            ii2Var.setAlpha(1.0f);
        }
        ig0Var.i(null);
        haaVar.setDivider(z);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        haa haaVar = new haa(context, false, false, nvbVar, false);
        haaVar.setCellBackgroundVisible(false);
        return haaVar;
    }
}
