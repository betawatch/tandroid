// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8a b;

    public /* synthetic */ w8a(x8a x8aVar, byte b) {
        this.a = b;
        this.b = x8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x8a x8aVar = this.b;
        switch (b) {
            case 0:
                x8aVar.requestLayout();
                break;
            default:
                y8a y8aVar = x8aVar.S;
                OverScroller overScroller = x8aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (y8aVar.h0 + y8aVar.l0 < a.getCurrentActionBarHeight() + y8aVar.U.b && y8aVar.l0 > (-x8aVar.f())) {
                        x8aVar.l(-x8aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -x8aVar.f();
                    float f2 = currY;
                    x8aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        x8aVar.postOnAnimation(x8aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), an.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), an.M(2400.0f));
                        overScroller.abortAnimation();
                        x8aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
