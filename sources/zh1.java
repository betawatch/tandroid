// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zh1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public final /* synthetic */ fq7 c;

    public /* synthetic */ zh1(fq7 fq7Var, byte b) {
        this.a = b;
        this.c = fq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fq7 fq7Var = this.c;
        switch (b) {
            case 0:
                mi1 mi1Var = (mi1) fq7Var;
                mi1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mi1Var.q0.invalidate();
                if (!this.b && mi1Var.r0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 1:
                d78 d78Var = (d78) fq7Var;
                d78Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d78Var.b0.invalidate();
                if (!this.b && d78Var.c0 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            case 2:
                e9b e9bVar = (e9b) fq7Var;
                e9bVar.I2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p8b p8bVar = e9bVar.H2;
                if (p8bVar != null) {
                    p8bVar.invalidate();
                }
                if (!this.b && e9bVar.I2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
            default:
                oxe oxeVar = (oxe) fq7Var;
                oxeVar.n2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxeVar.m2.invalidate();
                if (!this.b && oxeVar.n2 > 0.5f) {
                    this.b = true;
                    break;
                }
                break;
        }
    }
}
