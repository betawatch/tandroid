// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ww4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn0 b;

    public /* synthetic */ ww4(fn0 fn0Var, byte b) {
        this.a = b;
        this.b = fn0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fn0 fn0Var = this.b;
        switch (b) {
            case 0:
                ((hx4) fn0Var.c).invalidate();
                break;
            default:
                ((hx4) fn0Var.c).invalidate();
                break;
        }
    }
}
