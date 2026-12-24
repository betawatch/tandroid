// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ygc extends xkc {
    static {
        xkc.h(new ygc());
    }

    public static ykc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, td6 td6Var, View.OnClickListener onClickListener2) {
        ykc M = ykc.M(ygc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = td6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        int i;
        ImageView imageView;
        zgc zgcVar = (zgc) view;
        CharSequence charSequence = ykcVar.m;
        boolean z2 = ykcVar.f;
        View.OnClickListener onClickListener = ykcVar.E;
        Object obj = ykcVar.H;
        td6 td6Var = obj != null ? (td6) obj : null;
        boolean z3 = ykcVar.u;
        View.OnClickListener onClickListener2 = ykcVar.F;
        ImageView imageView2 = zgcVar.n;
        TextView textView = zgcVar.d;
        wgc wgcVar = zgcVar.c;
        xgc xgcVar = zgcVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : bn.cloneSpans(charSequence));
        int i2 = 0;
        fi6[] fi6VarArr = (fi6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fi6.class);
        if (fi6VarArr != null) {
            while (i2 < fi6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(fi6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(fi6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(fi6VarArr[i2]);
                int i3 = i2;
                fi6 fi6Var = fi6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                fi6 fi6Var2 = new fi6(xgcVar, fi6Var.a, fi6Var.d, null);
                fi6 fi6Var3 = fi6VarArr[i3];
                fi6Var2.f = fi6Var3.f;
                fi6Var2.h = fi6Var3.h;
                fi6Var2.n = fi6Var3.n;
                if (!fi6Var3.n || fp2.h(p0c.u0(p0c.A6, zgcVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, fi6VarArr[i3].h);
                    imageView = imageView2;
                    fi6Var2.a(p0c.p1(Math.min(1.0f, 0.07f / max), -1), p0c.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(fi6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!zgcVar.h || z2) {
            i = 0;
            wgcVar.setVisibility(z2 ? 0 : 8);
            xgcVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            wgcVar.setVisibility(0);
            xgcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = wgcVar.animate().alpha(0.0f).withEndAction(new eyb(zgcVar, (byte) 18));
            TimeInterpolator timeInterpolator = a73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            xgcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        zgcVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        zgcVar.setClipChildren(z2);
        wgcVar.setText(spannableStringBuilder);
        xgcVar.setText(spannableStringBuilder);
        xgcVar.setTextIsSelectable((z5 || !(fi6VarArr == null || fi6VarArr.length == 0)) ? i : 1);
        xgcVar.setOnLinkPressListener(td6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        zgcVar.b = z;
        zgcVar.setWillNotDraw(!z);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return TextUtils.equals(ykcVar.m, ykcVar2.m) && ykcVar.f == ykcVar2.f;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new zgc(context, k0cVar);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
