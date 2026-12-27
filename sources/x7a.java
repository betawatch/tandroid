// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y7a b;

    public /* synthetic */ x7a(y7a y7aVar, byte b) {
        this.a = b;
        this.b = y7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y7a y7aVar = this.b;
        switch (b) {
            case 0:
                y7aVar.requestLayout();
                break;
            default:
                z7a z7aVar = y7aVar.S;
                OverScroller overScroller = y7aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (z7aVar.h0 + z7aVar.l0 < a.getCurrentActionBarHeight() + z7aVar.U.b && z7aVar.l0 > (-y7aVar.f())) {
                        y7aVar.l(-y7aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -y7aVar.f();
                    float f2 = currY;
                    y7aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        y7aVar.postOnAnimation(y7aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), an.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), an.M(2400.0f));
                        overScroller.abortAnimation();
                        y7aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
