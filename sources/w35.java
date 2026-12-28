// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w35 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new w35());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        hba hbaVar = (hba) view;
        vo2 vo2Var = d3fVar.l;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        hbaVar.x.setVisibility(8);
        hbaVar.L = null;
        hbaVar.M = null;
        cg0 cg0Var = hbaVar.c;
        cg0Var.setRoundRadius(nm.M(20.0f));
        cg0Var.setImageDrawable(vo2Var);
        eh0 eh0Var = hbaVar.d;
        eh0Var.k(charSequence);
        boolean[] zArr = hbaVar.s;
        zArr[0] = false;
        hbaVar.setSubtitle(charSequence2);
        cke.W(hbaVar.e, zArr[0] ? aje.h5 : aje.l5, hbaVar.a);
        ji2 ji2Var = hbaVar.w;
        if (ji2Var != null) {
            ji2Var.setAlpha(1.0f);
        }
        eh0Var.i(null);
        hbaVar.setDivider(z);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        hba hbaVar = new hba(context, false, false, wieVar, false);
        hbaVar.setCellBackgroundVisible(false);
        return hbaVar;
    }
}
