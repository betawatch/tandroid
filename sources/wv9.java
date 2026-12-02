// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv9 b;

    public /* synthetic */ wv9(xv9 xv9Var, byte b) {
        this.a = b;
        this.b = xv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xv9 xv9Var = this.b;
        switch (b) {
            case 0:
                xv9Var.requestLayout();
                break;
            default:
                yv9 yv9Var = xv9Var.P;
                OverScroller overScroller = xv9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (yv9Var.e0 + yv9Var.i0 < a.getCurrentActionBarHeight() + yv9Var.R.b && yv9Var.i0 > (-xv9Var.f())) {
                        xv9Var.l(-xv9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -xv9Var.f();
                    float f2 = currY;
                    xv9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        xv9Var.postOnAnimation(xv9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), gl.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), gl.M(2400.0f));
                        overScroller.abortAnimation();
                        xv9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
