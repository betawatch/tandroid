// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class yq9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new yq9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        TL_iv.RichText richText;
        zq9 zq9Var = (zq9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        xq9 xq9Var = (xq9) cecVar.I;
        nl9 nl9Var = zq9Var.r;
        zq9Var.a = kl0Var;
        zq9Var.s = xq9Var;
        zq9Var.f(pl.M(16.0f), pl.M(1.0f), pl.M(16.0f), pl.M(8.0f));
        zq9Var.c(kl0Var);
        if (xq9Var != null) {
            richText = (TL_iv.RichText) ((en9) xq9Var).a.u3.get(Long.valueOf(kl0Var.t));
        } else {
            richText = null;
        }
        if (String.valueOf(nl9Var.getText()).equals(wr9.l(richText))) {
            return;
        }
        nl9Var.setTextSilently(tx3.m(wr9.r(richText, null, true), nl9Var.getPaint().getFontMetricsInt(), false, null, 0));
        nl9Var.f();
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new zq9(context, stbVar);
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
