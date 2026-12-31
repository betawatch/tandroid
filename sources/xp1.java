// default package

import android.animation.AnimatorSet;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;

    public /* synthetic */ xp1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xz1 xz1Var;
        FrameLayout frameLayout;
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                if (wu1Var.h3 == this && (xz1Var = wu1Var.f1) != null && (frameLayout = wu1Var.g3) != null) {
                    xz1Var.j(frameLayout, false, true);
                    break;
                }
                break;
            case 1:
                z77 z77Var = wu1Var.A5;
                if (z77Var != null && wu1Var.u9 != null) {
                    int max = Math.max(0, z77Var.k.ttl_period - (wu1Var.getConnectionsManager().getCurrentTime() - wu1Var.A5.k.date));
                    wu1Var.u9.setSubtext(rf6.a0(null, null, 2131753807, max < 86400 ? pm.h0(max, false, true) : rf6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
                    pm.i3(wu1Var.v9, 1000L);
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet = wu1Var.Ea;
                if (animatorSet != null && !animatorSet.isRunning()) {
                    wu1Var.Ea.start();
                    break;
                }
                break;
        }
    }
}
