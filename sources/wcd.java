// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wcd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ cdd a;
    public final /* synthetic */ rdd b;
    public final /* synthetic */ rdd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public wcd(cdd cddVar, rdd rddVar, rdd rddVar2, int i, View view) {
        this.a = cddVar;
        this.b = rddVar;
        this.c = rddVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        cdd cddVar = this.a;
        bdd bddVar = cddVar.a;
        bddVar.d(animatedFraction);
        float b = bddVar.b();
        PathInterpolator pathInterpolator = ycd.e;
        int i = Build.VERSION.SDK_INT;
        rdd rddVar = this.b;
        hdd gddVar = i >= 34 ? new gdd(rddVar) : i >= 30 ? new fdd(rddVar) : i >= 29 ? new edd(rddVar) : new ddd(rddVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            odd oddVar = rddVar.a;
            if (i3 == 0) {
                gddVar.c(i2, oddVar.f(i2));
            } else {
                xw5 f = oddVar.f(i2);
                xw5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                gddVar.c(i2, rdd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        ycd.g(this.e, gddVar.b(), Collections.singletonList(cddVar));
    }
}
