// default package

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz9 b;

    public /* synthetic */ xz9(yz9 yz9Var, byte b) {
        this.a = b;
        this.b = yz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yz9 yz9Var = this.b;
        switch (b) {
            case 0:
                yz9Var.requestLayout();
                break;
            default:
                zz9 zz9Var = yz9Var.P;
                OverScroller overScroller = yz9Var.r;
                if (!overScroller.computeScrollOffset()) {
                    if (zz9Var.e0 + zz9Var.i0 < a.getCurrentActionBarHeight() + zz9Var.R.b && zz9Var.i0 > (-yz9Var.f())) {
                        yz9Var.l(-yz9Var.f(), 0.0f, 180.0f);
                        break;
                    }
                } else {
                    int currY = overScroller.getCurrY();
                    float f = -yz9Var.f();
                    float f2 = currY;
                    yz9Var.k(f2);
                    if ((f2 > f && currY < 0) || overScroller.isFinished()) {
                        yz9Var.postOnAnimation(yz9Var.s);
                        break;
                    } else {
                        float min = currY >= 0 ? Math.min(overScroller.getCurrVelocity(), bm.M(1200.0f)) : -Math.min(overScroller.getCurrVelocity(), bm.M(2400.0f));
                        overScroller.abortAnimation();
                        yz9Var.l(currY < 0 ? f : 0.0f, min, 380.0f);
                        break;
                    }
                }
                break;
        }
    }
}
