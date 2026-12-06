// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x7a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a8a b;

    public /* synthetic */ x7a(a8a a8aVar, byte b) {
        this.a = b;
        this.b = a8aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a8a a8aVar = this.b;
        switch (b) {
            case 0:
                a8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8aVar.W.i0.invalidate();
                break;
            case 1:
                a8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8aVar.W.i0.invalidate();
                break;
            default:
                a8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8aVar.W.i0.invalidate();
                break;
        }
    }
}
