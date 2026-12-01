// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wh9 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new wh9());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        xh9 xh9Var = (xh9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) fdcVar.H;
        int i = fdcVar.A;
        String str = (String) fdcVar.m;
        boolean z2 = fdcVar.e;
        ysb ysbVar = xh9Var.P;
        u69 u69Var = xh9Var.c;
        vh9 vh9Var = xh9Var.b0;
        if (vh9Var == null || xh9Var.a0 != stargiftattributepattern.document.id) {
            xh9Var.a0 = stargiftattributepattern.document.id;
            if (vh9Var != null) {
                vh9Var.o(u69Var);
            }
            vh9 vh9Var2 = new vh9(3, xh9Var.W, stargiftattributepattern.document);
            xh9Var.b0 = vh9Var2;
            aub.x(xh9Var, vh9Var2, ctb.E8, ysbVar, PorterDuff.Mode.SRC_IN);
        }
        if (u69Var.isAttachedToWindow()) {
            xh9Var.b0.b(u69Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, ysbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new cdc(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        xh9Var.j(charSequence, 0, xh9Var.b0);
        xh9Var.setChecked(z2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new xh9(i, ysbVar, context);
    }
}
