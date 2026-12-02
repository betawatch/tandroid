// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class x9c extends bec {
    static {
        bec.h(new x9c());
    }

    public static cec i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, ma6 ma6Var, View.OnClickListener onClickListener2) {
        cec L = cec.L(x9c.class);
        L.d = i;
        L.m = charSequence;
        L.f = z;
        L.u = false;
        L.E = onClickListener;
        L.H = ma6Var;
        L.F = onClickListener2;
        return L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        int i;
        ImageView imageView;
        y9c y9cVar = (y9c) view;
        CharSequence charSequence = cecVar.m;
        boolean z2 = cecVar.f;
        View.OnClickListener onClickListener = cecVar.E;
        Object obj = cecVar.H;
        ma6 ma6Var = obj != null ? (ma6) obj : null;
        boolean z3 = cecVar.u;
        View.OnClickListener onClickListener2 = cecVar.F;
        ImageView imageView2 = y9cVar.n;
        TextView textView = y9cVar.d;
        v9c v9cVar = y9cVar.c;
        w9c w9cVar = y9cVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : om.cloneSpans(charSequence));
        int i2 = 0;
        ye6[] ye6VarArr = (ye6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ye6.class);
        if (ye6VarArr != null) {
            while (i2 < ye6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(ye6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(ye6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(ye6VarArr[i2]);
                int i3 = i2;
                ye6 ye6Var = ye6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                ye6 ye6Var2 = new ye6(w9cVar, ye6Var.a, ye6Var.d, null);
                ye6 ye6Var3 = ye6VarArr[i3];
                ye6Var2.f = ye6Var3.f;
                ye6Var2.h = ye6Var3.h;
                ye6Var2.n = ye6Var3.n;
                if (!ye6Var3.n || lo2.h(xtb.v0(xtb.G6, y9cVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, ye6VarArr[i3].h);
                    imageView = imageView2;
                    ye6Var2.a(xtb.p1(Math.min(1.0f, 0.07f / max), -1), xtb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(ye6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!y9cVar.h || z2) {
            i = 0;
            v9cVar.setVisibility(z2 ? 0 : 8);
            w9cVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            v9cVar.setVisibility(0);
            w9cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = v9cVar.animate().alpha(0.0f).withEndAction(new dyb(y9cVar, (byte) 7));
            TimeInterpolator timeInterpolator = j63.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            w9cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        y9cVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        y9cVar.setClipChildren(z2);
        v9cVar.setText(spannableStringBuilder);
        w9cVar.setText(spannableStringBuilder);
        w9cVar.setTextIsSelectable((z5 || !(ye6VarArr == null || ye6VarArr.length == 0)) ? i : 1);
        w9cVar.setOnLinkPressListener(ma6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        y9cVar.b = z;
        y9cVar.setWillNotDraw(!z);
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return TextUtils.equals(cecVar.m, cecVar2.m) && cecVar.f == cecVar2.f;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new y9c(context, stbVar);
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
