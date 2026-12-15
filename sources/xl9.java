// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xl9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new xl9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        yl9 yl9Var = (yl9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) kicVar.H;
        int i = kicVar.A;
        String str = (String) kicVar.m;
        boolean z2 = kicVar.e;
        cyb cybVar = yl9Var.P;
        jb9 jb9Var = yl9Var.c;
        wl9 wl9Var = yl9Var.d0;
        if (wl9Var == null || yl9Var.c0 != stargiftattributepattern.document.id) {
            yl9Var.c0 = stargiftattributepattern.document.id;
            if (wl9Var != null) {
                wl9Var.o(jb9Var);
            }
            wl9 wl9Var2 = new wl9(3, yl9Var.b0, stargiftattributepattern.document);
            yl9Var.d0 = wl9Var2;
            izb.x(yl9Var, wl9Var2, gyb.y8, cybVar, PorterDuff.Mode.SRC_IN);
        }
        if (jb9Var.isAttachedToWindow()) {
            yl9Var.d0.b(jb9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, cybVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new hic(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        yl9Var.k(charSequence, 0, yl9Var.d0);
        yl9Var.setChecked(z2);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new yl9(i, cybVar, context);
    }
}
