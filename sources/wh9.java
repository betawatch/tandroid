// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wh9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new wh9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        xh9 xh9Var = (xh9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) hdcVar.H;
        int i = hdcVar.A;
        String str = (String) hdcVar.m;
        boolean z2 = hdcVar.e;
        atb atbVar = xh9Var.P;
        w69 w69Var = xh9Var.c;
        vh9 vh9Var = xh9Var.b0;
        if (vh9Var == null || xh9Var.a0 != stargiftattributepattern.document.id) {
            xh9Var.a0 = stargiftattributepattern.document.id;
            if (vh9Var != null) {
                vh9Var.o(w69Var);
            }
            vh9 vh9Var2 = new vh9(3, xh9Var.W, stargiftattributepattern.document);
            xh9Var.b0 = vh9Var2;
            cub.x(xh9Var, vh9Var2, etb.E8, atbVar, PorterDuff.Mode.SRC_IN);
        }
        if (w69Var.isAttachedToWindow()) {
            xh9Var.b0.b(w69Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, atbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new edc(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        xh9Var.j(charSequence, 0, xh9Var.b0);
        xh9Var.setChecked(z2);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new xh9(i, atbVar, context);
    }
}
