// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vza extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: uza
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                vza vzaVar = vza.this;
                int i2 = vzaVar.a;
                if (i2 <= 0 || (i = vzaVar.b) <= 0) {
                    vzaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                vzaVar.a = i3;
                if (vzaVar.c != null) {
                    float[] fArr = vzaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        vzaVar.end();
                        return;
                    }
                    float interpolation = vzaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = vzaVar.e;
                    float f = fArr2[0];
                    vzaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    vzaVar.c.onAnimationUpdate(vzaVar);
                }
            }
        });
        int duration = (int) (getDuration() / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
