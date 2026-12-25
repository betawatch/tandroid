// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wnb extends FrameLayout implements w6c {
    public u5c H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public tq4 M;
    public float N;
    public boolean O;
    public hh1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public a79 f;
    public TextView h;
    public TextView n;
    public TextView r;
    public TextView s;
    public TextView w;
    public View x;
    public int y;

    @Override // android.view.View
    public final void invalidate() {
        TextView textView = this.s;
        TextView textView2 = this.r;
        TextView textView3 = this.n;
        TextView textView4 = this.h;
        super.invalidate();
        this.f.invalidate();
        int i = this.y;
        int i2 = d7c.Ej;
        if (i != d7c.v0(null, i2, false)) {
            this.y = d7c.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(d7c.I(cn.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(cn.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(d7c.I(cn.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(cn.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(d7c.I(cn.M(10.0f), mr2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(cn.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(d7c.I(cn.M(10.0f), mr2.p(this.y, v28.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(cn.M(6.0f));
        }
        f8c.X(this.H.getTextView(), d7c.A6, null);
        f8c.h(d7c.X6, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tq4 tq4Var = this.M;
        if (tq4Var != null) {
            tq4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) tq4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tq4 tq4Var = this.M;
        if (tq4Var != null) {
            tq4Var.a = false;
            ((AnimatorSet) tq4Var.d).cancel();
        }
    }

    @Override // w6c
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == d7c.v0(null, d7c.Ej, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
