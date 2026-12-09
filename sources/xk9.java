// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xk9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new xk9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        yk9 yk9Var = (yk9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) sgcVar.H;
        int i = sgcVar.A;
        String str = (String) sgcVar.m;
        boolean z2 = sgcVar.e;
        iwb iwbVar = yk9Var.P;
        la9 la9Var = yk9Var.c;
        wk9 wk9Var = yk9Var.d0;
        if (wk9Var == null || yk9Var.c0 != stargiftattributepattern.document.id) {
            yk9Var.c0 = stargiftattributepattern.document.id;
            if (wk9Var != null) {
                wk9Var.o(la9Var);
            }
            wk9 wk9Var2 = new wk9(3, yk9Var.b0, stargiftattributepattern.document);
            yk9Var.d0 = wk9Var2;
            lxb.x(yk9Var, wk9Var2, nwb.E8, iwbVar, PorterDuff.Mode.SRC_IN);
        }
        if (la9Var.isAttachedToWindow()) {
            yk9Var.d0.b(la9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, iwbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new pgc(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        yk9Var.k(charSequence, 0, yk9Var.d0);
        yk9Var.setChecked(z2);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new yk9(i, iwbVar, context);
    }
}
