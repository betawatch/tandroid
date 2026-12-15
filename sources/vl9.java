// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vl9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new vl9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        wl9 wl9Var = (wl9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) iicVar.H;
        int i = iicVar.A;
        String str = (String) iicVar.m;
        boolean z2 = iicVar.e;
        ayb aybVar = wl9Var.P;
        hb9 hb9Var = wl9Var.c;
        ul9 ul9Var = wl9Var.d0;
        if (ul9Var == null || wl9Var.c0 != stargiftattributepattern.document.id) {
            wl9Var.c0 = stargiftattributepattern.document.id;
            if (ul9Var != null) {
                ul9Var.o(hb9Var);
            }
            ul9 ul9Var2 = new ul9(3, wl9Var.b0, stargiftattributepattern.document);
            wl9Var.d0 = ul9Var2;
            gzb.x(wl9Var, ul9Var2, eyb.y8, aybVar, PorterDuff.Mode.SRC_IN);
        }
        if (hb9Var.isAttachedToWindow()) {
            wl9Var.d0.b(hb9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, aybVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new fic(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        wl9Var.k(charSequence, 0, wl9Var.d0);
        wl9Var.setChecked(z2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new wl9(i, aybVar, context);
    }
}
