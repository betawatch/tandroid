// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yaf extends yef {
    static {
        yef.h(new yaf());
    }

    public static zef i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, w76 w76Var, View.OnClickListener onClickListener2) {
        zef M = zef.M(yaf.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = w76Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        int i;
        ImageView imageView;
        zaf zafVar = (zaf) view;
        CharSequence charSequence = zefVar.m;
        boolean z2 = zefVar.f;
        View.OnClickListener onClickListener = zefVar.E;
        Object obj = zefVar.H;
        w76 w76Var = obj != null ? (w76) obj : null;
        boolean z3 = zefVar.u;
        View.OnClickListener onClickListener2 = zefVar.F;
        ImageView imageView2 = zafVar.n;
        TextView textView = zafVar.d;
        waf wafVar = zafVar.c;
        xaf xafVar = zafVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : pn.cloneSpans(charSequence));
        int i2 = 0;
        hc6[] hc6VarArr = (hc6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hc6.class);
        if (hc6VarArr != null) {
            while (i2 < hc6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(hc6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(hc6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(hc6VarArr[i2]);
                int i3 = i2;
                hc6 hc6Var = hc6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                hc6 hc6Var2 = new hc6(xafVar, hc6Var.a, hc6Var.d, null);
                hc6 hc6Var3 = hc6VarArr[i3];
                hc6Var2.f = hc6Var3.f;
                hc6Var2.h = hc6Var3.h;
                hc6Var2.n = hc6Var3.n;
                if (!hc6Var3.n || im2.h(eve.u0(eve.A6, zafVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, hc6VarArr[i3].h);
                    imageView = imageView2;
                    hc6Var2.a(eve.q1(Math.min(1.0f, 0.07f / max), -1), eve.q1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(hc6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!zafVar.h || z2) {
            i = 0;
            wafVar.setVisibility(z2 ? 0 : 8);
            xafVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            wafVar.setVisibility(0);
            xafVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = wafVar.animate().alpha(0.0f).withEndAction(new t9f(zafVar, (byte) 3));
            TimeInterpolator timeInterpolator = q33.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            xafVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        zafVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        zafVar.setClipChildren(z2);
        wafVar.setText(spannableStringBuilder);
        xafVar.setText(spannableStringBuilder);
        xafVar.setTextIsSelectable((z5 || !(hc6VarArr == null || hc6VarArr.length == 0)) ? i : 1);
        xafVar.setOnLinkPressListener(w76Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        zafVar.b = z;
        zafVar.setWillNotDraw(!z);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return TextUtils.equals(zefVar.m, zefVar2.m) && zefVar.f == zefVar2.f;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new zaf(context, aveVar);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
