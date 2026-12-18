// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vs9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new vs9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ws9 ws9Var = (ws9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) zqcVar.H;
        int i = zqcVar.A;
        String str = (String) zqcVar.m;
        boolean z2 = zqcVar.e;
        f6c f6cVar = ws9Var.S;
        ei9 ei9Var = ws9Var.c;
        us9 us9Var = ws9Var.g0;
        if (us9Var == null || ws9Var.f0 != stargiftattributepattern.document.id) {
            ws9Var.f0 = stargiftattributepattern.document.id;
            if (us9Var != null) {
                us9Var.o(ei9Var);
            }
            us9 us9Var2 = new us9(3, ws9Var.e0, stargiftattributepattern.document);
            ws9Var.g0 = us9Var2;
            m7c.x(ws9Var, us9Var2, j6c.y8, f6cVar, PorterDuff.Mode.SRC_IN);
        }
        if (ei9Var.isAttachedToWindow()) {
            ws9Var.g0.b(ei9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = cm.x1(charSequence, str, f6cVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new wqc(cm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ws9Var.k(charSequence, 0, ws9Var.g0);
        ws9Var.setChecked(z2);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ws9(i, f6cVar, context);
    }
}
