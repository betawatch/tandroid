// default package

import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ z26(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                i36 i36Var = sVar.x;
                if (sVar.o0 && sVar.getVisibility() == 0 && !sVar.R(true)) {
                    i36Var.setAlpha(1.0f);
                    i36Var.setScaleX(1.0f);
                    i36Var.setScaleY(1.0f);
                    sVar.K.setAlpha(1.0f);
                    break;
                }
                break;
            case 1:
                x6a x6aVar = sVar.a0;
                if (x6aVar != null && x6aVar.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = sVar.K0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        sVar.d0();
                        break;
                    }
                }
                break;
            case 2:
                OvershootInterpolator overshootInterpolator = s.S2;
                sVar.b0();
                break;
            case 3:
                OvershootInterpolator overshootInterpolator2 = s.S2;
                sVar.r();
                break;
            default:
                OvershootInterpolator overshootInterpolator3 = s.S2;
                sVar.E();
                break;
        }
    }
}
