// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class vw9 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new vw9());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ww9 ww9Var = (ww9) view;
        jn0 jn0Var = (jn0) lceVar.H;
        dz9 dz9Var = (dz9) lceVar.I;
        ix9 ix9Var = ww9Var.d;
        boolean z2 = ww9Var.f != jn0Var;
        ww9Var.f = jn0Var;
        ww9Var.h = dz9Var;
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            ww9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = r3a.r(pageblockdetails.title, null, true);
            if (!jn0Var.s) {
                jn0Var.s = true;
                jn0Var.r = r.length() == 0 || (r3a.q(0, r.length(), r) & 1) != 0;
            }
            ix9Var.setAutoBold(jn0Var.r);
            if (z2 || !String.valueOf(ix9Var.getText()).equals(r3a.l(pageblockdetails.title))) {
                ix9Var.setTextSilently(r);
                ix9Var.f();
            }
        }
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ww9(context, krdVar);
    }

    @Override // kce
    public final boolean f() {
        return false;
    }
}
