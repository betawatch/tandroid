// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y4d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ e5d a;
    public final /* synthetic */ t5d b;
    public final /* synthetic */ t5d c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public y4d(e5d e5dVar, t5d t5dVar, t5d t5dVar2, int i, View view) {
        this.a = e5dVar;
        this.b = t5dVar;
        this.c = t5dVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        e5d e5dVar = this.a;
        d5d d5dVar = e5dVar.a;
        d5dVar.d(animatedFraction);
        float b = d5dVar.b();
        PathInterpolator pathInterpolator = a5d.e;
        int i = Build.VERSION.SDK_INT;
        t5d t5dVar = this.b;
        j5d i5dVar = i >= 34 ? new i5d(t5dVar) : i >= 30 ? new h5d(t5dVar) : i >= 29 ? new g5d(t5dVar) : new f5d(t5dVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            q5d q5dVar = t5dVar.a;
            if (i3 == 0) {
                i5dVar.c(i2, q5dVar.f(i2));
            } else {
                gs5 f = q5dVar.f(i2);
                gs5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                i5dVar.c(i2, t5d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        a5d.g(this.e, i5dVar.b(), Collections.singletonList(e5dVar));
    }
}
