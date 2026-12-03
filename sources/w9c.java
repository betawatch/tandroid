// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w9c extends aec {
    static {
        aec.h(new w9c());
    }

    public static bec i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, la6 la6Var, View.OnClickListener onClickListener2) {
        bec L = bec.L(w9c.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = la6Var;
        L.F = onClickListener2;
        return L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        int i;
        ImageView imageView;
        x9c x9cVar = (x9c) view;
        CharSequence charSequence = becVar.m;
        boolean z2 = becVar.f;
        View.OnClickListener onClickListener = becVar.E;
        Object obj = becVar.H;
        la6 la6Var = obj != null ? (la6) obj : null;
        boolean z3 = becVar.u;
        View.OnClickListener onClickListener2 = becVar.F;
        ImageView imageView2 = x9cVar.n;
        TextView textView = x9cVar.d;
        u9c u9cVar = x9cVar.c;
        v9c v9cVar = x9cVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : om.cloneSpans(charSequence));
        int i2 = 0;
        xe6[] xe6VarArr = (xe6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xe6.class);
        if (xe6VarArr != null) {
            while (i2 < xe6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(xe6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(xe6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(xe6VarArr[i2]);
                int i3 = i2;
                xe6 xe6Var = xe6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                xe6 xe6Var2 = new xe6(v9cVar, xe6Var.a, xe6Var.d, null);
                xe6 xe6Var3 = xe6VarArr[i3];
                xe6Var2.f = xe6Var3.f;
                xe6Var2.h = xe6Var3.h;
                xe6Var2.n = xe6Var3.n;
                if (!xe6Var3.n || lo2.h(wtb.v0(wtb.G6, x9cVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, xe6VarArr[i3].h);
                    imageView = imageView2;
                    xe6Var2.a(wtb.p1(Math.min(1.0f, 0.07f / max), -1), wtb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(xe6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!x9cVar.h || z2) {
            i = 0;
            u9cVar.setVisibility(z2 ? 0 : 8);
            v9cVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            u9cVar.setVisibility(0);
            v9cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = u9cVar.animate().alpha(0.0f).withEndAction(new cyb(x9cVar, (byte) 7));
            TimeInterpolator timeInterpolator = j63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            v9cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        x9cVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        x9cVar.setClipChildren(z2);
        u9cVar.setText(spannableStringBuilder);
        v9cVar.setText(spannableStringBuilder);
        v9cVar.setTextIsSelectable((z5 || !(xe6VarArr == null || xe6VarArr.length == 0)) ? i : 1);
        v9cVar.setOnLinkPressListener(la6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        x9cVar.b = z;
        x9cVar.setWillNotDraw(!z);
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return TextUtils.equals(becVar.m, becVar2.m) && becVar.f == becVar2.f;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new x9c(context, rtbVar);
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }

    @Override // aec
    public final boolean f() {
        return false;
    }
}
