// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zh9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new zh9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ai9 ai9Var = (ai9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) cecVar.H;
        int i = cecVar.A;
        String str = (String) cecVar.m;
        boolean z2 = cecVar.e;
        ai9Var.getClass();
        ShapeDrawable K = xtb.K(ol.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = ol.v1(charSequence, str, ai9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new zdc(ol.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ai9Var.j(charSequence, 0, K);
        ai9Var.setChecked(z2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        ai9 ai9Var = new ai9(0, stbVar, context, false, false);
        ai9Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        ai9Var.c(xtb.E8, xtb.F8);
        ai9Var.g(-1, PorterDuff.Mode.MULTIPLY);
        ai9Var.c.setTranslationX(ol.M(2.0f));
        ai9Var.a(2);
        ai9Var.setBackground(null);
        return ai9Var;
    }
}
