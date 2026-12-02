// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vva extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: uva
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                vva vvaVar = vva.this;
                int i2 = vvaVar.a;
                if (i2 <= 0 || (i = vvaVar.b) <= 0) {
                    vvaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                vvaVar.a = i3;
                if (vvaVar.c != null) {
                    float[] fArr = vvaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        vvaVar.end();
                        return;
                    }
                    float interpolation = vvaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = vvaVar.e;
                    float f = fArr2[0];
                    vvaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    vvaVar.c.onAnimationUpdate(vvaVar);
                }
            }
        });
        int duration = (int) (getDuration() / ol.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
