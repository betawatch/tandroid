// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xza extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: wza
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                xza xzaVar = xza.this;
                int i2 = xzaVar.a;
                if (i2 <= 0 || (i = xzaVar.b) <= 0) {
                    xzaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                xzaVar.a = i3;
                if (xzaVar.c != null) {
                    float[] fArr = xzaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        xzaVar.end();
                        return;
                    }
                    float interpolation = xzaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = xzaVar.e;
                    float f = fArr2[0];
                    xzaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    xzaVar.c.onAnimationUpdate(xzaVar);
                }
            }
        });
        int duration = (int) (getDuration() / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
