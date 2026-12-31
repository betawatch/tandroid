// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v7b extends FrameLayout implements tue {
    public pte H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public gk4 M;
    public float N;
    public boolean O;
    public gf1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public ti8 f;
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
        int i2 = ave.Ej;
        if (i != ave.v0(null, i2, false)) {
            this.y = ave.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(pm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(pm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), en2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(pm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(ave.I(pm.M(10.0f), en2.p(this.y, ws7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(pm.M(6.0f));
        }
        bwe.X(this.H.getTextView(), ave.A6, null);
        bwe.h(ave.X6, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gk4 gk4Var = this.M;
        if (gk4Var != null) {
            gk4Var.b = true;
            AnimatorSet animatorSet = (AnimatorSet) gk4Var.e;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gk4 gk4Var = this.M;
        if (gk4Var != null) {
            gk4Var.b = false;
            ((AnimatorSet) gk4Var.e).cancel();
        }
    }

    @Override // tue
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == ave.v0(null, ave.Ej, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
