// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y66 implements Animator.AnimatorListener {
    public final /* synthetic */ int H;
    public final /* synthetic */ qo9 I;
    public final /* synthetic */ c76 J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final qo9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public y66(c76 c76Var, qo9 qo9Var, int i, float f, float f2, float f3, float f4, int i2, qo9 qo9Var2) {
        this.J = c76Var;
        this.H = i2;
        this.I = qo9Var2;
        this.f = i;
        this.e = qo9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new ug0(this, (byte) 6));
        ofFloat.setTarget(qo9Var.a);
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
        int i = this.H;
        qo9 qo9Var = this.I;
        c76 c76Var = this.J;
        if (i <= 0) {
            c76Var.y.a(c76Var.L, qo9Var);
        } else {
            c76Var.a.add(qo9Var.a);
            this.n = true;
            if (i > 0) {
                c76Var.L.post(new y15(c76Var, this, i));
            }
        }
        View view = c76Var.Q;
        View view2 = qo9Var.a;
        if (view == view2 && view2 == view) {
            c76Var.Q = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
