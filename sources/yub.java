// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yub implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zub b;

    public /* synthetic */ yub(zub zubVar, byte b) {
        this.a = b;
        this.b = zubVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zub zubVar = this.b;
        switch (b) {
            case 0:
                zubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.invalidate();
                break;
            case 1:
                zubVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.invalidate();
                break;
            case 2:
                zubVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.s = floatValue;
                zubVar.x = (int) ((zubVar.h * floatValue) + 0.0f);
                zubVar.invalidate();
                break;
            default:
                zubVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zubVar.y = zubVar.r + ((int) Math.ceil((zubVar.n - r0) * r4));
                zubVar.invalidate();
                break;
        }
    }
}
