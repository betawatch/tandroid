// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yz5 implements Animator.AnimatorListener {
    public final /* synthetic */ int E;
    public final /* synthetic */ ig9 F;
    public final /* synthetic */ c06 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final ig9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public yz5(c06 c06Var, ig9 ig9Var, int i, float f, float f2, float f3, float f4, int i2, ig9 ig9Var2) {
        this.G = c06Var;
        this.E = i2;
        this.F = ig9Var2;
        this.f = i;
        this.e = ig9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new kf0(this, (byte) 7));
        ofFloat.setTarget(ig9Var.a);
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
        ig9 ig9Var = this.F;
        c06 c06Var = this.G;
        if (i <= 0) {
            c06Var.y.a(c06Var.I, ig9Var);
        } else {
            c06Var.a.add(ig9Var.a);
            this.n = true;
            if (i > 0) {
                c06Var.I.post(new iw4(c06Var, this, i));
            }
        }
        View view = c06Var.N;
        View view2 = ig9Var.a;
        if (view == view2 && view2 == view) {
            c06Var.N = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
