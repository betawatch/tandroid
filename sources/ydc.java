// default package

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ydc extends yhc {
    static {
        yhc.h(new ydc());
    }

    public static zhc i(int i, CharSequence charSequence, boolean z, View.OnClickListener onClickListener, cd6 cd6Var, View.OnClickListener onClickListener2) {
        zhc M = zhc.M(ydc.class);
        M.d = i;
        M.m = charSequence;
        M.f = z;
        M.u = false;
        M.E = onClickListener;
        M.H = cd6Var;
        M.F = onClickListener2;
        return M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        int i;
        ImageView imageView;
        zdc zdcVar = (zdc) view;
        CharSequence charSequence = zhcVar.m;
        boolean z2 = zhcVar.f;
        View.OnClickListener onClickListener = zhcVar.E;
        Object obj = zhcVar.H;
        cd6 cd6Var = obj != null ? (cd6) obj : null;
        boolean z3 = zhcVar.u;
        View.OnClickListener onClickListener2 = zhcVar.F;
        ImageView imageView2 = zdcVar.n;
        TextView textView = zdcVar.d;
        wdc wdcVar = zdcVar.c;
        xdc xdcVar = zdcVar.f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence == null ? "" : bn.cloneSpans(charSequence));
        int i2 = 0;
        oh6[] oh6VarArr = (oh6[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), oh6.class);
        if (oh6VarArr != null) {
            while (i2 < oh6VarArr.length) {
                int spanStart = spannableStringBuilder.getSpanStart(oh6VarArr[i2]);
                int spanEnd = spannableStringBuilder.getSpanEnd(oh6VarArr[i2]);
                boolean z4 = z3;
                spannableStringBuilder.removeSpan(oh6VarArr[i2]);
                int i3 = i2;
                oh6 oh6Var = oh6VarArr[i3];
                View.OnClickListener onClickListener3 = onClickListener2;
                oh6 oh6Var2 = new oh6(xdcVar, oh6Var.a, oh6Var.d, null);
                oh6 oh6Var3 = oh6VarArr[i3];
                oh6Var2.f = oh6Var3.f;
                oh6Var2.h = oh6Var3.h;
                oh6Var2.n = oh6Var3.n;
                if (!oh6Var3.n || hp2.h(vxb.u0(vxb.A6, zdcVar.a)) <= 0.5d) {
                    imageView = imageView2;
                } else {
                    float max = Math.max(0.05f, oh6VarArr[i3].h);
                    imageView = imageView2;
                    oh6Var2.a(vxb.p1(Math.min(1.0f, 0.07f / max), -1), vxb.p1(Math.min(1.0f, 0.115f / max), -1));
                }
                spannableStringBuilder.setSpan(oh6Var2, spanStart, spanEnd, 33);
                i2 = i3 + 1;
                z3 = z4;
                onClickListener2 = onClickListener3;
                imageView2 = imageView;
            }
        }
        View.OnClickListener onClickListener4 = onClickListener2;
        boolean z5 = z3;
        ImageView imageView3 = imageView2;
        if (!zdcVar.h || z2) {
            i = 0;
            wdcVar.setVisibility(z2 ? 0 : 8);
            xdcVar.setVisibility(!z2 ? 0 : 8);
        } else {
            i = 0;
            wdcVar.setVisibility(0);
            xdcVar.setVisibility(0);
            ViewPropertyAnimator withEndAction = wdcVar.animate().alpha(0.0f).withEndAction(new vtb(zdcVar, (byte) 20));
            TimeInterpolator timeInterpolator = f73.h;
            withEndAction.setInterpolator(timeInterpolator).setDuration(320L).start();
            xdcVar.animate().alpha(1.0f).setInterpolator(timeInterpolator).setDuration(320L).start();
        }
        zdcVar.h = z2;
        textView.setVisibility(z2 ? i : 8);
        textView.setOnClickListener(onClickListener);
        zdcVar.setClipChildren(z2);
        wdcVar.setText(spannableStringBuilder);
        xdcVar.setText(spannableStringBuilder);
        xdcVar.setTextIsSelectable((z5 || !(oh6VarArr == null || oh6VarArr.length == 0)) ? i : 1);
        xdcVar.setOnLinkPressListener(cd6Var);
        imageView3.setVisibility(onClickListener4 != null ? i : 8);
        imageView3.setOnClickListener(onClickListener4);
        zdcVar.b = z;
        zdcVar.setWillNotDraw(!z);
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return TextUtils.equals(zhcVar.m, zhcVar2.m) && zhcVar.f == zhcVar2.f;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new zdc(context, rxbVar);
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
