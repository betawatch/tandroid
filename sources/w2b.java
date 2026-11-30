// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w2b extends LinearLayout implements hq7 {
    public long a;
    public final int b;
    public final ah2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public w2b(int i, trb trbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = wec.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = xrb.G6;
        vsb.X(textView, i2, trbVar);
        ls2.q(13.0f, 1, 2131744804, textView, null);
        textView.setGravity(5);
        textView.setTypeface(hl.o());
        addView(textView, rwe.r(-2, -2, 5));
        ah2 ah2Var = new ah2(this, context, context.getResources().getDrawable(R.drawable.star_small_inner).mutate());
        this.c = ah2Var;
        ah2Var.n = true;
        ah2Var.getDrawable().r(false, true);
        ah2Var.setTypeface(hl.o());
        vsb.U(ah2Var, i2, trbVar);
        ah2Var.setTextSize(hl.M(13.0f));
        ah2Var.setGravity(5);
        ah2Var.setPadding(hl.M(19.0f), 0, 0, 0);
        addView(ah2Var, rwe.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(hl.M(15.0f), hl.M(4.0f), hl.M(15.0f), hl.M(4.0f));
    }

    public final void a(boolean z) {
        long j;
        boolean z2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        e1b v = e1b.v(i, false);
        ah2 ah2Var = this.c;
        ah2Var.a();
        if (this.a == wec.h(i).e()) {
            z2 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = kt0.g(i).h(this.a, false);
            boolean z3 = h == null || h.status == null;
            j = (h == null || (tL_starsRevenueStatus = h.status) == null) ? 0L : tL_starsRevenueStatus.current_balance.amount;
            z2 = z3;
        }
        long j2 = this.e;
        if (j > j2 && j2 != -1) {
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new opa(this, (byte) 7));
            this.f.addListener(new gs9(this, (byte) 19));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (!z2) {
            ah2Var.setText(xd6.E(j, ' '));
            this.e = j;
            return;
        }
        if (this.d == null) {
            SpannableString spannableString = new SpannableString("x");
            this.d = spannableString;
            spannableString.setSpan(new gd6(hl.M(48.0f), ah2Var), 0, this.d.length(), 33);
        }
        ah2Var.c(this.d, z, true);
        this.e = -1L;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.z3) {
            a(true);
        } else if (i == lq7.D3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        lq7.f(i).b(this, lq7.z3);
        lq7.f(i).b(this, lq7.D3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        lq7.f(i).n(this, lq7.z3);
        lq7.f(i).n(this, lq7.D3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(a.getCurrentActionBarHeight(), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        if (this.a != j) {
            this.a = j;
            a(true);
        }
    }
}
