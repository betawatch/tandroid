// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h31 b;

    public /* synthetic */ w11(h31 h31Var, byte b) {
        this.a = b;
        this.b = h31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h31 h31Var = this.b;
        switch (b) {
            case 0:
                FrameLayout frameLayout = h31Var.h;
                l21 l21Var = h31Var.e;
                d21 d21Var = h31Var.q;
                if (d21Var != null && !l21Var.top) {
                    d21Var.b(0.0f);
                    h31Var.q.c(h31Var);
                }
                l21Var.transitionRunningExit = false;
                l21Var.onExitTransitionEnd();
                l21Var.onHide();
                frameLayout.removeView(h31Var.f);
                frameLayout.removeOnLayoutChangeListener(h31Var.c);
                l21Var.onDetach();
                Runnable runnable = h31Var.w;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                FrameLayout frameLayout2 = h31Var.h;
                frameLayout2.removeView(h31Var.f);
                frameLayout2.removeOnLayoutChangeListener(h31Var.c);
                break;
            default:
                h31Var.b();
                break;
        }
    }
}
