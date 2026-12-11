// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ zs7(bt7 bt7Var, long j, byte b) {
        this.a = b;
        this.b = bt7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bt7 bt7Var = this.b;
        switch (b) {
            case 0:
                bt7Var.a.presentFragment(hw1.ha(j));
                break;
            case 1:
                bt7Var.a.presentFragment(ProfileActivity.b3(j));
                break;
            default:
                ms7 ms7Var = bt7Var.a;
                Activity parentActivity = ms7Var.getParentActivity();
                int i = jwb.uj;
                ewb ewbVar = bt7Var.b;
                e41 v = m41.v(parentActivity, ms7Var, null, 1, this.c, 1, jwb.w0(i, ewbVar), jwb.w0(jwb.wj, ewbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
