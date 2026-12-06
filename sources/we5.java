// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class we5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af5 b;

    public /* synthetic */ we5(af5 af5Var, byte b) {
        this.a = b;
        this.b = af5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        af5 af5Var = this.b;
        switch (b) {
            case 0:
                af5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                af5Var.i();
                ye5 ye5Var = af5Var.a;
                if (ye5Var.getParent() != null) {
                    af5Var.n.updateViewLayout(ye5Var, af5Var.s);
                    break;
                }
                break;
            default:
                af5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ye5 ye5Var2 = af5Var.a;
                if (ye5Var2.getParent() != null) {
                    af5Var.n.updateViewLayout(ye5Var2, af5Var.s);
                    break;
                }
                break;
        }
    }
}
