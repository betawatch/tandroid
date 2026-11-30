// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vx4 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new vx4());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        p5a p5aVar = (p5a) view;
        in2 in2Var = tacVar.l;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        p5aVar.x.setVisibility(8);
        p5aVar.I = null;
        p5aVar.J = null;
        de0 de0Var = p5aVar.c;
        de0Var.setRoundRadius(gl.M(20.0f));
        de0Var.setImageDrawable(in2Var);
        ff0 ff0Var = p5aVar.d;
        ff0Var.k(charSequence);
        boolean[] zArr = p5aVar.s;
        zArr[0] = false;
        p5aVar.setSubtitle(charSequence2);
        nrb.W(p5aVar.e, zArr[0] ? pqb.n5 : pqb.r5, p5aVar.a);
        xg2 xg2Var = p5aVar.w;
        if (xg2Var != null) {
            xg2Var.setAlpha(1.0f);
        }
        ff0Var.i(null);
        p5aVar.setDivider(z);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        p5a p5aVar = new p5a(context, false, false, kqbVar, false);
        p5aVar.setCellBackgroundVisible(false);
        return p5aVar;
    }
}
