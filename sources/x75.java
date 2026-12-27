// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x75 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new x75());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        jka jkaVar = (jka) view;
        jr2 jr2Var = zaeVar.l;
        CharSequence charSequence = zaeVar.m;
        CharSequence charSequence2 = zaeVar.n;
        jkaVar.x.setVisibility(8);
        jkaVar.L = null;
        jkaVar.M = null;
        vg0 vg0Var = jkaVar.c;
        vg0Var.setRoundRadius(an.M(20.0f));
        vg0Var.setImageDrawable(jr2Var);
        xh0 xh0Var = jkaVar.d;
        xh0Var.k(charSequence);
        boolean[] zArr = jkaVar.s;
        zArr[0] = false;
        jkaVar.setSubtitle(charSequence2);
        hrd.W(jkaVar.e, zArr[0] ? fqd.h5 : fqd.l5, jkaVar.a);
        vk2 vk2Var = jkaVar.w;
        if (vk2Var != null) {
            vk2Var.setAlpha(1.0f);
        }
        xh0Var.i(null);
        jkaVar.setDivider(z);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        jka jkaVar = new jka(context, false, false, bqdVar, false);
        jkaVar.setCellBackgroundVisible(false);
        return jkaVar;
    }
}
