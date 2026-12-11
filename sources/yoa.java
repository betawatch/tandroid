// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yoa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ypa b;
    public final /* synthetic */ era c;

    public /* synthetic */ yoa(era eraVar, ypa ypaVar, byte b) {
        this.a = b;
        this.c = eraVar;
        this.b = ypaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ypa ypaVar = this.b;
        era eraVar = this.c;
        switch (b) {
            case 0:
                eraVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ypaVar.h.invalidate();
                break;
            default:
                eraVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ypaVar.h.invalidate();
                break;
        }
    }
}
