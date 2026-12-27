// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y26 implements uje {
    public final /* synthetic */ s a;

    public /* synthetic */ y26(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        q5a q5aVar;
        s sVar = this.a;
        if (sVar.V == null || (q5aVar = sVar.b0) == null) {
            return;
        }
        float max = Math.max(1.01f, Math.min(10.0f, q5aVar.d));
        ValueAnimator valueAnimator = sVar.e2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        vje vjeVar = sVar.c2;
        if (vjeVar != null && vjeVar.K && vjeVar.L) {
            float max2 = Math.max(1.0f, Math.min(max, f));
            sVar.d2 = max2;
            float f2 = (max2 - 1.0f) / (max - 1.0f);
            sVar.D0 = f2;
            sVar.V.G(f2);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.d2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
        sVar.e2 = ofFloat;
        ofFloat.addUpdateListener(new kp1(sVar, max, (byte) 6));
        sVar.e2.setDuration(260L);
        sVar.e2.addListener(new c36(sVar, (byte) 0));
        sVar.e2.setInterpolator(c93.h);
        sVar.e2.start();
    }
}
