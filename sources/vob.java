// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vob extends FrameLayout implements e8c {
    public b7c H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public vq4 M;
    public float N;
    public boolean O;
    public jh1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public x79 f;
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
        int i2 = l8c.Ej;
        if (i != l8c.v0(null, i2, false)) {
            this.y = l8c.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(cn.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(cn.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), or2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(cn.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(l8c.I(cn.M(10.0f), or2.p(this.y, j38.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(cn.M(6.0f));
        }
        n9c.X(this.H.getTextView(), l8c.A6, null);
        n9c.h(l8c.X6, null, this.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vq4 vq4Var = this.M;
        if (vq4Var != null) {
            vq4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) vq4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vq4 vq4Var = this.M;
        if (vq4Var != null) {
            vq4Var.a = false;
            ((AnimatorSet) vq4Var.d).cancel();
        }
    }

    @Override // e8c
    public final void updateColors() {
        try {
            if (this.f == null || this.h == null || this.y == l8c.v0(null, l8c.Ej, false)) {
                return;
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
