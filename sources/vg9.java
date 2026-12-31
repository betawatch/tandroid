// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vg9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new vg9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        wg9 wg9Var = (wg9) view;
        twc twcVar = (twc) affVar.H;
        int i = affVar.A;
        String str = (String) affVar.m;
        boolean z2 = affVar.e;
        wg9Var.getClass();
        ShapeDrawable I = ave.I(pm.M(20.0f), twcVar.center_color | (-16777216));
        CharSequence charSequence = twcVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pm.y1(charSequence, str, wg9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new xef(pm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        wg9Var.k(charSequence, 0, I);
        wg9Var.setChecked(z2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        wg9 wg9Var = new wg9(0, wueVar, context, false, false);
        wg9Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        wg9Var.c(ave.y8, ave.z8);
        wg9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        wg9Var.c.setTranslationX(pm.M(2.0f));
        wg9Var.a(2);
        wg9Var.setBackground(null);
        return wg9Var;
    }
}
