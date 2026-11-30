// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x7c extends zbc {
    static {
        zbc.h(new x7c());
    }

    public static acc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, u86 u86Var, View.OnClickListener onClickListener2) {
        acc K = acc.K(x7c.class);
        K.d = i;
        K.m = charSequence;
        K.f = z;
        K.u = false;
        K.E = onClickListener;
        K.H = u86Var;
        K.F = onClickListener2;
        return K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        int i;
        ImageView imageView;
        y7c y7cVar = (y7c) view;
        CharSequence charSequence = accVar.m;
        boolean z2 = accVar.f;
        View.OnClickListener onClickListener = accVar.E;
        Object obj = accVar.H;
        u86 u86Var = obj != null ? (u86) obj : null;
        boolean z3 = accVar.u;
        View.OnClickListener onClickListener2 = accVar.F;
        ImageView imageView2 = y7cVar.n;
        TextView textView = y7cVar.d;
        v7c v7cVar = y7cVar.c;
        w7c w7cVar = y7cVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : hm.cloneSpans(charSequence));
        int i2 = 0;
        gd6[] gd6VarArr = (gd6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gd6.class);
        if (gd6VarArr != null) {
            while (i2 < gd6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(gd6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(gd6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(gd6VarArr[i2]);
                int i3 = i2;
                gd6 gd6Var = gd6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                gd6 gd6Var2 = new gd6(w7cVar, gd6Var.a, gd6Var.d, null);
                gd6 gd6Var3 = gd6VarArr[i3];
                gd6Var2.f = gd6Var3.f;
                gd6Var2.h = gd6Var3.h;
                gd6Var2.n = gd6Var3.n;
                if (!gd6Var3.n || fn2.h(xrb.v0(xrb.G6, y7cVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, gd6VarArr[i3].h);
                    imageView = imageView2;
                    gd6Var2.a(xrb.p1(Math.min(1.0f, 0.07f / max), -1), xrb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(gd6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!y7cVar.h || z2) {
            i = 0;
            v7cVar.setVisibility(z2 ? 0 : 8);
            w7cVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            v7cVar.setVisibility(0);
            w7cVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = v7cVar.animate().alpha(0.0f).withEndAction(new y1c(y7cVar, (byte) 5));
            TimeInterpolator timeInterpolator = v43.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            w7cVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        y7cVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        y7cVar.setClipChildren(z2);
        v7cVar.setText(spannableStringBuilder);
        w7cVar.setText(spannableStringBuilder);
        w7cVar.setTextIsSelectable((z5 || !(gd6VarArr == null || gd6VarArr.length == 0)) ? i : 1);
        w7cVar.setOnLinkPressListener(u86Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        y7cVar.b = z;
        y7cVar.setWillNotDraw(!z);
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return TextUtils.equals(accVar.m, accVar2.m) && accVar.f == accVar2.f;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new y7c(context, trbVar);
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d;
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
