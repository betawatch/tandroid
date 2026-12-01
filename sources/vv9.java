// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv9 b;

    public /* synthetic */ vv9(wv9 wv9Var, byte b) {
        this.a = b;
        this.b = wv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wv9 wv9Var = this.b;
        switch (b) {
            case 0:
                wv9Var.requestLayout();
                break;
            default:
                xv9 xv9Var = wv9Var.P;
                OverScroller overScroller = wv9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (xv9Var.e0 + xv9Var.i0 < a.getCurrentActionBarHeight() + xv9Var.R.b && xv9Var.i0 > (-wv9Var.f())) {
                        wv9Var.l(-wv9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -wv9Var.f();
                    float f2 = currY;
                    wv9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        wv9Var.postOnAnimation(wv9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), gl.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), gl.M(2400.0f));
                        overScroller.abortAnimation();
                        wv9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
