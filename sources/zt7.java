// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bu7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ zt7(bu7 bu7Var, long j, byte b) {
        this.a = b;
        this.b = bu7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bu7 bu7Var = this.b;
        switch (b) {
            case 0:
                bu7Var.a.presentFragment(gw1.da(j));
                break;
            case 1:
                bu7Var.a.presentFragment(ProfileActivity.b3(j));
                break;
            default:
                mt7 mt7Var = bu7Var.a;
                Activity parentActivity = mt7Var.getParentActivity();
                int i = cyb.oj;
                yxb yxbVar = bu7Var.b;
                e41 v = m41.v(parentActivity, mt7Var, null, 1, this.c, 1, cyb.u0(i, yxbVar), cyb.u0(cyb.qj, yxbVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
