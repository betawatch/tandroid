// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class wv9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new wv9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        xv9 xv9Var = (xv9) view;
        jn0 jn0Var = (jn0) zaeVar.H;
        dy9 dy9Var = (dy9) zaeVar.I;
        jw9 jw9Var = xv9Var.d;
        boolean z2 = xv9Var.f != jn0Var;
        xv9Var.f = jn0Var;
        xv9Var.h = dy9Var;
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            xv9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = s2a.r(pageblockdetails.title, null, true);
            if (!jn0Var.s) {
                jn0Var.s = true;
                jn0Var.r = r.length() == 0 || (s2a.q(0, r.length(), r) & 1) != 0;
            }
            jw9Var.setAutoBold(jn0Var.r);
            if (z2 || !String.valueOf(jw9Var.getText()).equals(s2a.l(pageblockdetails.title))) {
                jw9Var.setTextSilently(r);
                jw9Var.f();
            }
        }
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new xv9(context, bqdVar);
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
