// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wnc extends xrc {
    static {
        xrc.h(new wnc());
    }

    public static yrc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, sj6 sj6Var, View.OnClickListener onClickListener2) {
        yrc M = yrc.M(wnc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = sj6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        int i;
        ImageView imageView;
        xnc xncVar = (xnc) view;
        CharSequence charSequence = yrcVar.m;
        boolean z2 = yrcVar.f;
        View.OnClickListener onClickListener = yrcVar.E;
        Object obj = yrcVar.H;
        sj6 sj6Var = obj != null ? (sj6) obj : null;
        boolean z3 = yrcVar.u;
        View.OnClickListener onClickListener2 = yrcVar.F;
        ImageView imageView2 = xncVar.n;
        TextView textView = xncVar.d;
        unc uncVar = xncVar.c;
        vnc vncVar = xncVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : co.cloneSpans(charSequence));
        int i2 = 0;
        do6[] do6VarArr = (do6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), do6.class);
        if (do6VarArr != null) {
            while (i2 < do6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(do6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(do6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(do6VarArr[i2]);
                int i3 = i2;
                do6 do6Var = do6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                do6 do6Var2 = new do6(vncVar, do6Var.a, do6Var.d, null);
                do6 do6Var3 = do6VarArr[i3];
                do6Var2.f = do6Var3.f;
                do6Var2.h = do6Var3.h;
                do6Var2.n = do6Var3.n;
                if (!do6Var3.n || mr2.h(d7c.u0(d7c.A6, xncVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, do6VarArr[i3].h);
                    imageView = imageView2;
                    do6Var2.a(d7c.q1(Math.min(1.0f, 0.07f / max), -1), d7c.q1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(do6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!xncVar.h || z2) {
            i = 0;
            uncVar.setVisibility(z2 ? 0 : 8);
            vncVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            uncVar.setVisibility(0);
            vncVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = uncVar.animate().alpha(0.0f).withEndAction(new ulc(xncVar, (byte) 2));
            TimeInterpolator timeInterpolator = k93.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            vncVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        xncVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        xncVar.setClipChildren(z2);
        uncVar.setText(spannableStringBuilder);
        vncVar.setText(spannableStringBuilder);
        vncVar.setTextIsSelectable((z5 || !(do6VarArr == null || do6VarArr.length == 0)) ? i : 1);
        vncVar.setOnLinkPressListener(sj6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        xncVar.b = z;
        xncVar.setWillNotDraw(!z);
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return TextUtils.equals(yrcVar.m, yrcVar2.m) && yrcVar.f == yrcVar2.f;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new xnc(context, z6cVar);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }

    @Override // xrc
    public final boolean f() {
        return false;
    }
}
