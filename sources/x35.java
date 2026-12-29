// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x35 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new x35());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        bda bdaVar = (bda) view;
        wo2 wo2Var = v6fVar.l;
        CharSequence charSequence = v6fVar.m;
        CharSequence charSequence2 = v6fVar.n;
        bdaVar.x.setVisibility(8);
        bdaVar.L = null;
        bdaVar.M = null;
        cg0 cg0Var = bdaVar.c;
        cg0Var.setRoundRadius(nm.M(20.0f));
        cg0Var.setImageDrawable(wo2Var);
        eh0 eh0Var = bdaVar.d;
        eh0Var.k(charSequence);
        boolean[] zArr = bdaVar.s;
        zArr[0] = false;
        bdaVar.setSubtitle(charSequence2);
        ane.W(bdaVar.e, zArr[0] ? yle.h5 : yle.l5, bdaVar.a);
        ki2 ki2Var = bdaVar.w;
        if (ki2Var != null) {
            ki2Var.setAlpha(1.0f);
        }
        eh0Var.i(null);
        bdaVar.setDivider(z);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        bda bdaVar = new bda(context, false, false, uleVar, false);
        bdaVar.setCellBackgroundVisible(false);
        return bdaVar;
    }
}
