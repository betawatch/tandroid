// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ye9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new ye9());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ze9 ze9Var = (ze9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tacVar.H;
        int i = tacVar.A;
        String str = (String) tacVar.m;
        boolean z2 = tacVar.e;
        ze9Var.getClass();
        ShapeDrawable K = pqb.K(gl.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, ze9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new qac(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ze9Var.j(charSequence, 0, K);
        ze9Var.setChecked(z2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        ze9 ze9Var = new ze9(0, kqbVar, context, false, false);
        ze9Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        ze9Var.c(pqb.E8, pqb.F8);
        ze9Var.g(-1, PorterDuff.Mode.MULTIPLY);
        ze9Var.c.setTranslationX(gl.M(2.0f));
        ze9Var.a(2);
        ze9Var.setBackground(null);
        return ze9Var;
    }
}
