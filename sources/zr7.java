// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ zr7(bs7 bs7Var, long j, byte b) {
        this.a = b;
        this.b = bs7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bs7 bs7Var = this.b;
        switch (b) {
            case 0:
                bs7Var.a.presentFragment(bw1.ga(j));
                break;
            case 1:
                bs7Var.a.presentFragment(ProfileActivity.Q2(j));
                break;
            default:
                lr7 lr7Var = bs7Var.a;
                Activity parentActivity = lr7Var.getParentActivity();
                int i = lvb.wj;
                hvb hvbVar = bs7Var.b;
                u31 v = c41.v(parentActivity, lr7Var, null, 1, this.c, 1, lvb.v0(i, hvbVar), lvb.v0(lvb.yj, hvbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
