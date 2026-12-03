// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class zk9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new zk9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        al9 al9Var = (al9) view;
        jl0 jl0Var = (jl0) becVar.H;
        gn9 gn9Var = (gn9) becVar.I;
        ml9 ml9Var = al9Var.d;
        boolean z2 = al9Var.f != jl0Var;
        al9Var.f = jl0Var;
        al9Var.h = gn9Var;
        TL_iv.PageBlock pageBlock = jl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            al9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = vr9.r(pageblockdetails.title, null, true);
            if (!jl0Var.s) {
                jl0Var.s = true;
                jl0Var.r = r.length() == 0 || (vr9.q(0, r.length(), r) & 1) != 0;
            }
            ml9Var.setAutoBold(jl0Var.r);
            if (z2 || !String.valueOf(ml9Var.getText()).equals(vr9.l(pageblockdetails.title))) {
                ml9Var.setTextSilently(r);
                ml9Var.f();
            }
        }
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new al9(context, rtbVar);
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}
