// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xad implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ dbd a;
    public final /* synthetic */ sbd b;
    public final /* synthetic */ sbd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public xad(dbd dbdVar, sbd sbdVar, sbd sbdVar2, int i, View view) {
        this.a = dbdVar;
        this.b = sbdVar;
        this.c = sbdVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        dbd dbdVar = this.a;
        cbd cbdVar = dbdVar.a;
        cbdVar.d(animatedFraction);
        float b = cbdVar.b();
        PathInterpolator pathInterpolator = zad.e;
        int i = Build.VERSION.SDK_INT;
        sbd sbdVar = this.b;
        ibd hbdVar = i >= 34 ? new hbd(sbdVar) : i >= 30 ? new gbd(sbdVar) : i >= 29 ? new fbd(sbdVar) : new ebd(sbdVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            pbd pbdVar = sbdVar.a;
            if (i3 == 0) {
                hbdVar.c(i2, pbdVar.f(i2));
            } else {
                yv5 f = pbdVar.f(i2);
                yv5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                hbdVar.c(i2, sbd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        zad.g(this.e, hbdVar.b(), Collections.singletonList(dbdVar));
    }
}
