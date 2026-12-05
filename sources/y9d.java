// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y9d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ead a;
    public final /* synthetic */ tad b;
    public final /* synthetic */ tad c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public y9d(ead eadVar, tad tadVar, tad tadVar2, int i, View view) {
        this.a = eadVar;
        this.b = tadVar;
        this.c = tadVar2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ead eadVar = this.a;
        dad dadVar = eadVar.a;
        dadVar.d(animatedFraction);
        float b = dadVar.b();
        PathInterpolator pathInterpolator = aad.e;
        int i = Build.VERSION.SDK_INT;
        tad tadVar = this.b;
        jad iadVar = i >= 34 ? new iad(tadVar) : i >= 30 ? new had(tadVar) : i >= 29 ? new gad(tadVar) : new fad(tadVar);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            qad qadVar = tadVar.a;
            if (i3 == 0) {
                iadVar.c(i2, qadVar.f(i2));
            } else {
                nu5 f = qadVar.f(i2);
                nu5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                iadVar.c(i2, tad.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        aad.g(this.e, iadVar.b(), Collections.singletonList(eadVar));
    }
}
