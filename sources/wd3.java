// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class wd3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee3 b;

    public /* synthetic */ wd3(ee3 ee3Var, ef9 ef9Var, byte b) {
        this.a = b;
        this.b = ee3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ee3 ee3Var = this.b;
        switch (b) {
            case 0:
                ee3Var.Q();
                break;
            default:
                ee3Var.M();
                break;
        }
    }
}
