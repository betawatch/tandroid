// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7f implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x7f b;

    public /* synthetic */ v7f(x7f x7fVar, byte b) {
        this.a = b;
        this.b = x7fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x7f x7fVar = this.b;
        switch (b) {
            case 0:
                bd bdVar = x7fVar.f;
                bdVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                bdVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                bdVar.invalidate();
                break;
            default:
                x7fVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x7fVar.h();
                break;
        }
    }
}
