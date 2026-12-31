// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xaf extends zef {
    static {
        zef.h(new xaf());
    }

    public static aff i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, z96 z96Var, View.OnClickListener onClickListener2) {
        aff M = aff.M(xaf.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = z96Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        int i;
        ImageView imageView;
        yaf yafVar = (yaf) view;
        CharSequence charSequence = affVar.m;
        boolean z2 = affVar.f;
        View.OnClickListener onClickListener = affVar.E;
        Object obj = affVar.H;
        z96 z96Var = obj != null ? (z96) obj : null;
        boolean z3 = affVar.u;
        View.OnClickListener onClickListener2 = affVar.F;
        ImageView imageView2 = yafVar.n;
        TextView textView = yafVar.d;
        vaf vafVar = yafVar.c;
        waf wafVar = yafVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : pn.cloneSpans(charSequence));
        int i2 = 0;
        je6[] je6VarArr = (je6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), je6.class);
        if (je6VarArr != null) {
            while (i2 < je6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(je6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(je6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(je6VarArr[i2]);
                int i3 = i2;
                je6 je6Var = je6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                je6 je6Var2 = new je6(wafVar, je6Var.a, je6Var.d, null);
                je6 je6Var3 = je6VarArr[i3];
                je6Var2.f = je6Var3.f;
                je6Var2.h = je6Var3.h;
                je6Var2.n = je6Var3.n;
                if (!je6Var3.n || en2.h(ave.u0(ave.A6, yafVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, je6VarArr[i3].h);
                    imageView = imageView2;
                    je6Var2.a(ave.q1(Math.min(1.0f, 0.07f / max), -1), ave.q1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(je6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!yafVar.h || z2) {
            i = 0;
            vafVar.setVisibility(z2 ? 0 : 8);
            wafVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            vafVar.setVisibility(0);
            wafVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = vafVar.animate().alpha(0.0f).withEndAction(new u8f(yafVar, (byte) 4));
            TimeInterpolator timeInterpolator = t43.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            wafVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        yafVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        yafVar.setClipChildren(z2);
        vafVar.setText(spannableStringBuilder);
        wafVar.setText(spannableStringBuilder);
        wafVar.setTextIsSelectable((z5 || !(je6VarArr == null || je6VarArr.length == 0)) ? i : 1);
        wafVar.setOnLinkPressListener(z96Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        yafVar.b = z;
        yafVar.setWillNotDraw(!z);
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return TextUtils.equals(affVar.m, affVar2.m) && affVar.f == affVar2.f;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new yaf(context, wueVar);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
