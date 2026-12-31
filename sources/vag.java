// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vag implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ bbg a;
    public final /* synthetic */ qbg b;
    public final /* synthetic */ qbg c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public vag(bbg bbgVar, qbg qbgVar, qbg qbgVar2, int i, View view) {
        this.a = bbgVar;
        this.b = qbgVar;
        this.c = qbgVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        bbg bbgVar = this.a;
        abg abgVar = bbgVar.a;
        abgVar.d(animatedFraction);
        float b = abgVar.b();
        PathInterpolator pathInterpolator = xag.e;
        int i = Build.VERSION.SDK_INT;
        qbg qbgVar = this.b;
        gbg fbgVar = i >= 34 ? new fbg(qbgVar) : i >= 30 ? new ebg(qbgVar) : i >= 29 ? new dbg(qbgVar) : new cbg(qbgVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            nbg nbgVar = qbgVar.a;
            if (i3 == 0) {
                fbgVar.c(i2, nbgVar.f(i2));
            } else {
                ut5 f = nbgVar.f(i2);
                ut5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                fbgVar.c(i2, qbg.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        xag.g(this.e, fbgVar.b(), Collections.singletonList(bbgVar));
    }
}
