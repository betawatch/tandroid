// default package

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xta extends TimeAnimator {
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
        setTimeListener(new TimeAnimator.TimeListener() { // from class: wta
            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                xta xtaVar = xta.this;
                int i2 = xtaVar.a;
                if (i2 <= 0 || (i = xtaVar.b) <= 0) {
                    xtaVar.end();
                    return;
                }
                int i3 = i2 - 1;
                xtaVar.a = i3;
                if (xtaVar.c != null) {
                    float[] fArr = xtaVar.e;
                    if (fArr == null || fArr.length != 2) {
                        xtaVar.end();
                        return;
                    }
                    float interpolation = xtaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                    float[] fArr2 = xtaVar.e;
                    float f = fArr2[0];
                    xtaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                    xtaVar.c.onAnimationUpdate(xtaVar);
                }
            }
        });
        int duration = (int) (getDuration() / hl.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
