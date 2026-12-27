// default package

import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ x26(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                g36 g36Var = sVar.x;
                if (sVar.o0 && sVar.getVisibility() == 0 && !sVar.R(true)) {
                    g36Var.setAlpha(1.0f);
                    g36Var.setScaleX(1.0f);
                    g36Var.setScaleY(1.0f);
                    sVar.K.setAlpha(1.0f);
                    break;
                }
                break;
            case 1:
                x5a x5aVar = sVar.a0;
                if (x5aVar != null && x5aVar.a == 3) {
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
