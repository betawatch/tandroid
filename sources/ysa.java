// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ysa extends TimeAnimator {
    public int a;
    public int b;
    public ValueAnimator.AnimatorUpdateListener c;
    public Float d;
    public float[] e;

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.c = animatorUpdateListener;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void end() {
        this.c = null;
        super.end();
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return this.d;
    }

    @Override // android.animation.ValueAnimator
    public final void setFloatValues(float[] fArr) {
        super.setFloatValues(fArr);
        this.e = fArr;
    }

    @Override // android.animation.TimeAnimator, android.animation.ValueAnimator, android.animation.Animator
    public final void start() {
        setTimeListener(new TimeAnimator.TimeListener() { // from class: xsa
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                ysa ysaVar = ysa.this;
                int i2 = ysaVar.a;
                if (i2 <= 0 || (i = ysaVar.b) <= 0) {
                    ysaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                ysaVar.a = i3;
                if (ysaVar.c != null) {
                    float[] fArr = ysaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        ysaVar.end();
                        return;
                    }
                    float interpolation = ysaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = ysaVar.e;
                    float f = fArr2[0];
                    ysaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    ysaVar.c.onAnimationUpdate(ysaVar);
                }
            }
        });
        int duration = (int) (getDuration() / hm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
