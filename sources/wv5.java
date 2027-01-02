// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wv5 implements Animator.AnimatorListener {
    public final /* synthetic */ int H;
    public final /* synthetic */ z89 I;
    public final /* synthetic */ zv5 J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final z89 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public wv5(zv5 zv5Var, z89 z89Var, int i, float f, float f2, float f3, float f4, int i2, z89 z89Var2) {
        this.J = zv5Var;
        this.H = i2;
        this.I = z89Var2;
        this.f = i;
        this.e = z89Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new uf0(this, (byte) 6));
        ofFloat.setTarget(z89Var.a);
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
        z89 z89Var = this.I;
        zv5 zv5Var = this.J;
        if (i <= 0) {
            zv5Var.y.a(zv5Var.L, z89Var);
        } else {
            zv5Var.a.add(z89Var.a);
            this.n = true;
            if (i > 0) {
                zv5Var.L.post(new qt4(zv5Var, this, i));
            }
        }
        View view = zv5Var.Q;
        View view2 = z89Var.a;
        if (view == view2 && view2 == view) {
            zv5Var.Q = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
