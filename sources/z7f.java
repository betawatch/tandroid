// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z7f implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b8f b;

    public /* synthetic */ z7f(b8f b8fVar, byte b) {
        this.a = b;
        this.b = b8fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b8f b8fVar = this.b;
        switch (b) {
            case 0:
                b8fVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b8fVar.h();
                b8fVar.g();
                break;
            default:
                b8fVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                b8fVar.h.invalidate();
                break;
        }
    }
}
