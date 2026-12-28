// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xk9 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new xk9());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        yk9 yk9Var = (yk9) view;
        tpc tpcVar = (tpc) d3fVar.H;
        int i = d3fVar.A;
        String str = (String) d3fVar.m;
        boolean z2 = d3fVar.e;
        sa9 sa9Var = yk9Var.c;
        wk9 wk9Var = yk9Var.g0;
        if (wk9Var == null || yk9Var.f0 != tpcVar.document.id) {
            yk9Var.f0 = tpcVar.document.id;
            if (wk9Var != null) {
                wk9Var.o(sa9Var);
            }
            yk9Var.g0 = new wk9(3, yk9Var.e0, tpcVar.document);
        }
        if (sa9Var.isAttachedToWindow()) {
            yk9Var.g0.b(sa9Var);
        }
        CharSequence charSequence = tpcVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = nm.y1(charSequence, str, yk9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new a3f(nm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        yk9Var.k(charSequence, 0, yk9Var.g0);
        yk9Var.setChecked(z2);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new yk9(i, wieVar, context);
    }
}
