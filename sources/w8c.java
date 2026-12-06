// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w8c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8c b;

    public /* synthetic */ w8c(y8c y8cVar, byte b) {
        this.a = b;
        this.b = y8cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y8c y8cVar = this.b;
        switch (b) {
            case 0:
                yo4 yo4Var = y8cVar.f;
                yo4Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                yo4Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                yo4Var.invalidate();
                break;
            default:
                y8cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y8cVar.h();
                break;
        }
    }
}
