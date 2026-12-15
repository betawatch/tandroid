// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class x06 implements Animator.AnimatorListener {
    public final /* synthetic */ int E;
    public final /* synthetic */ hh9 F;
    public final /* synthetic */ b16 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final hh9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public x06(b16 b16Var, hh9 hh9Var, int i, float f, float f2, float f3, float f4, int i2, hh9 hh9Var2) {
        this.G = b16Var;
        this.E = i2;
        this.F = hh9Var2;
        this.f = i;
        this.e = hh9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new lf0(this, (byte) 7));
        ofFloat.setTarget(hh9Var.a);
        ofFloat.addListener(this);
        this.y = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.x) {
            this.e.q(true);
        }
        this.x = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.y = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.w) {
            return;
        }
        int i = this.E;
        hh9 hh9Var = this.F;
        b16 b16Var = this.G;
        if (i <= 0) {
            b16Var.y.a(b16Var.I, hh9Var);
        } else {
            b16Var.a.add(hh9Var.a);
            this.n = true;
            if (i > 0) {
                b16Var.I.post(new yw4(b16Var, this, i));
            }
        }
        View view = b16Var.N;
        View view2 = hh9Var.a;
        if (view == view2 && view2 == view) {
            b16Var.N = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
