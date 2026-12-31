// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx0 b;

    public /* synthetic */ vx0(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                u1e u1eVar = new u1e();
                cy0 cy0Var = xx0Var.d;
                u1eVar.bot = gg7.w1(cy0Var.L).s1(cy0Var.M);
                u1eVar.enabled = false;
                ConnectionsManager.getInstance(cy0Var.L).sendRequest(u1eVar, new wx0(xx0Var, (byte) 1));
                break;
            case 1:
                cy0 cy0Var2 = xx0Var.d;
                gs0.d(cy0Var2.getContext(), cy0Var2.L, cy0Var2.M).k(false, null);
                break;
            default:
                cy0 cy0Var3 = xx0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    fo5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(cy0Var3.M));
                    pm.k3(parentLayout, "botPermissionLocation");
                    cy0Var3.m(true);
                    break;
                }
                break;
        }
    }
}
