// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x6e extends yae {
    static {
        yae.h(new x6e());
    }

    public static zae i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, mj6 mj6Var, View.OnClickListener onClickListener2) {
        zae M = zae.M(x6e.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = mj6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        int i;
        ImageView imageView;
        y6e y6eVar = (y6e) view;
        CharSequence charSequence = zaeVar.m;
        boolean z2 = zaeVar.f;
        View.OnClickListener onClickListener = zaeVar.E;
        Object obj = zaeVar.H;
        mj6 mj6Var = obj != null ? (mj6) obj : null;
        boolean z3 = zaeVar.u;
        View.OnClickListener onClickListener2 = zaeVar.F;
        ImageView imageView2 = y6eVar.n;
        TextView textView = y6eVar.d;
        v6e v6eVar = y6eVar.c;
        w6e w6eVar = y6eVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : ao.cloneSpans(charSequence));
        int i2 = 0;
        xn6[] xn6VarArr = (xn6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xn6.class);
        if (xn6VarArr != null) {
            while (i2 < xn6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(xn6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(xn6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(xn6VarArr[i2]);
                int i3 = i2;
                xn6 xn6Var = xn6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                xn6 xn6Var2 = new xn6(w6eVar, xn6Var.a, xn6Var.d, null);
                xn6 xn6Var3 = xn6VarArr[i3];
                xn6Var2.f = xn6Var3.f;
                xn6Var2.h = xn6Var3.h;
                xn6Var2.n = xn6Var3.n;
                if (!xn6Var3.n || fr2.h(fqd.u0(fqd.A6, y6eVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, xn6VarArr[i3].h);
                    imageView = imageView2;
                    xn6Var2.a(fqd.q1(Math.min(1.0f, 0.07f / max), -1), fqd.q1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(xn6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!y6eVar.h || z2) {
            i = 0;
            v6eVar.setVisibility(z2 ? 0 : 8);
            w6eVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            v6eVar.setVisibility(0);
            w6eVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = v6eVar.animate().alpha(0.0f).withEndAction(new u6e(y6eVar, (byte) 0));
            TimeInterpolator timeInterpolator = c93.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            w6eVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        y6eVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        y6eVar.setClipChildren(z2);
        v6eVar.setText(spannableStringBuilder);
        w6eVar.setText(spannableStringBuilder);
        w6eVar.setTextIsSelectable((z5 || !(xn6VarArr == null || xn6VarArr.length == 0)) ? i : 1);
        w6eVar.setOnLinkPressListener(mj6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        y6eVar.b = z;
        y6eVar.setWillNotDraw(!z);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return TextUtils.equals(zaeVar.m, zaeVar2.m) && zaeVar.f == zaeVar2.f;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new y6e(context, bqdVar);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
