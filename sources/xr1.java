// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ xr1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zz1 zz1Var;
        FrameLayout frameLayout;
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = cv1Var.ta;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    cv1Var.ta.start();
                    break;
                }
                break;
            default:
                if (cv1Var.d3 == this && (zz1Var = cv1Var.b1) != null && (frameLayout = cv1Var.c3) != null) {
                    zz1Var.j(frameLayout, false, true);
                    break;
                }
                break;
        }
    }
}
