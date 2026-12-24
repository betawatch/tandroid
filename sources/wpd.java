// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wpd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ cqd a;
    public final /* synthetic */ rqd b;
    public final /* synthetic */ rqd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public wpd(cqd cqdVar, rqd rqdVar, rqd rqdVar2, int i, View view) {
        this.a = cqdVar;
        this.b = rqdVar;
        this.c = rqdVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        cqd cqdVar = this.a;
        bqd bqdVar = cqdVar.a;
        bqdVar.d(animatedFraction);
        float b = bqdVar.b();
        PathInterpolator pathInterpolator = ypd.e;
        int i = Build.VERSION.SDK_INT;
        rqd rqdVar = this.b;
        hqd gqdVar = i >= 34 ? new gqd(rqdVar) : i >= 30 ? new fqd(rqdVar) : i >= 29 ? new eqd(rqdVar) : new dqd(rqdVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            oqd oqdVar = rqdVar.a;
            if (i3 == 0) {
                gqdVar.c(i2, oqdVar.f(i2));
            } else {
                b36 f = oqdVar.f(i2);
                b36 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                gqdVar.c(i2, rqd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        ypd.g(this.e, gqdVar.b(), Collections.singletonList(cqdVar));
    }
}
