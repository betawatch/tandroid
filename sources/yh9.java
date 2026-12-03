// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yh9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new yh9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        zh9 zh9Var = (zh9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) becVar.H;
        int i = becVar.A;
        String str = (String) becVar.m;
        boolean z2 = becVar.e;
        zh9Var.getClass();
        ShapeDrawable K = wtb.K(ol.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = ol.v1(charSequence, str, zh9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new ydc(ol.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        zh9Var.j(charSequence, 0, K);
        zh9Var.setChecked(z2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        zh9 zh9Var = new zh9(0, rtbVar, context, false, false);
        zh9Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        zh9Var.c(wtb.E8, wtb.F8);
        zh9Var.g(-1, PorterDuff.Mode.MULTIPLY);
        zh9Var.c.setTranslationX(ol.M(2.0f));
        zh9Var.a(2);
        zh9Var.setBackground(null);
        return zh9Var;
    }
}
