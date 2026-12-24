// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x1a b;

    public /* synthetic */ w1a(x1a x1aVar, byte b) {
        this.a = b;
        this.b = x1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x1a x1aVar = this.b;
        switch (b) {
            case 0:
                x1aVar.requestLayout();
                break;
            default:
                y1a y1aVar = x1aVar.P;
                OverScroller overScroller = x1aVar.r;
                if (!overScroller.computeScrollOffset()) {
                    if (y1aVar.e0 + y1aVar.i0 < a.getCurrentActionBarHeight() + y1aVar.R.b && y1aVar.i0 > (-x1aVar.f())) {
                        x1aVar.l(-x1aVar.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -x1aVar.f();
                    float f2 = currY;
                    x1aVar.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        x1aVar.postOnAnimation(x1aVar.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), bm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), bm.M(2400.0f));
                        overScroller.abortAnimation();
                        x1aVar.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
