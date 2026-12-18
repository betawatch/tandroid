// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ymb extends FrameLayout implements c6c {
    public z4c H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public pp4 M;
    public float N;
    public boolean O;
    public lg1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public l69 f;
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
        int i2 = j6c.Ej;
        if (i != j6c.v0(null, i2, false)) {
            this.y = j6c.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(cm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(cm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), lq2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(cm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(j6c.H(cm.M(10.0f), lq2.o(this.y, v18.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(cm.M(6.0f));
        }
        m7c.X(this.H.getTextView(), j6c.A6, null);
        m7c.h(j6c.X6, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pp4 pp4Var = this.M;
        if (pp4Var != null) {
            pp4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) pp4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pp4 pp4Var = this.M;
        if (pp4Var != null) {
            pp4Var.a = false;
            ((AnimatorSet) pp4Var.d).cancel();
        }
    }

    @Override // c6c
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == j6c.v0(null, j6c.Ej, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
