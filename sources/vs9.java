// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vs9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new vs9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ws9 ws9Var = (ws9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zaeVar.H;
        int i = zaeVar.A;
        String str = (String) zaeVar.m;
        boolean z2 = zaeVar.e;
        ws9Var.getClass();
        ShapeDrawable I = fqd.I(an.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = an.y1(charSequence, str, ws9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new wae(an.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ws9Var.k(charSequence, 0, I);
        ws9Var.setChecked(z2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        ws9 ws9Var = new ws9(0, bqdVar, context, false, false);
        ws9Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        ws9Var.c(fqd.y8, fqd.z8);
        ws9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        ws9Var.c.setTranslationX(an.M(2.0f));
        ws9Var.a(2);
        ws9Var.setBackground(null);
        return ws9Var;
    }
}
