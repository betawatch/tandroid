// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zmc extends yqc {
    static {
        yqc.h(new zmc());
    }

    public static zqc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, li6 li6Var, View.OnClickListener onClickListener2) {
        zqc M = zqc.M(zmc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = li6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        int i;
        ImageView imageView;
        anc ancVar = (anc) view;
        CharSequence charSequence = zqcVar.m;
        boolean z2 = zqcVar.f;
        View.OnClickListener onClickListener = zqcVar.E;
        Object obj = zqcVar.H;
        li6 li6Var = obj != null ? (li6) obj : null;
        boolean z3 = zqcVar.u;
        View.OnClickListener onClickListener2 = zqcVar.F;
        ImageView imageView2 = ancVar.n;
        TextView textView = ancVar.d;
        xmc xmcVar = ancVar.c;
        ymc ymcVar = ancVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : cn.cloneSpans(charSequence));
        int i2 = 0;
        xm6[] xm6VarArr = (xm6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xm6.class);
        if (xm6VarArr != null) {
            while (i2 < xm6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(xm6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(xm6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(xm6VarArr[i2]);
                int i3 = i2;
                xm6 xm6Var = xm6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                xm6 xm6Var2 = new xm6(ymcVar, xm6Var.a, xm6Var.d, null);
                xm6 xm6Var3 = xm6VarArr[i3];
                xm6Var2.f = xm6Var3.f;
                xm6Var2.h = xm6Var3.h;
                xm6Var2.n = xm6Var3.n;
                if (!xm6Var3.n || lq2.h(j6c.u0(j6c.A6, ancVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, xm6VarArr[i3].h);
                    imageView = imageView2;
                    xm6Var2.a(j6c.p1(Math.min(1.0f, 0.07f / max), -1), j6c.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(xm6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!ancVar.h || z2) {
            i = 0;
            xmcVar.setVisibility(z2 ? 0 : 8);
            ymcVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            xmcVar.setVisibility(0);
            ymcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = xmcVar.animate().alpha(0.0f).withEndAction(new stb(ancVar, (byte) 27));
            TimeInterpolator timeInterpolator = i83.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            ymcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        ancVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        ancVar.setClipChildren(z2);
        xmcVar.setText(spannableStringBuilder);
        ymcVar.setText(spannableStringBuilder);
        ymcVar.setTextIsSelectable((z5 || !(xm6VarArr == null || xm6VarArr.length == 0)) ? i : 1);
        ymcVar.setOnLinkPressListener(li6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        ancVar.b = z;
        ancVar.setWillNotDraw(!z);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return TextUtils.equals(zqcVar.m, zqcVar2.m) && zqcVar.f == zqcVar2.f;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new anc(context, f6cVar);
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d;
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
