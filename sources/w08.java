// default package

import android.app.Activity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;
    public final /* synthetic */ long c;

    public /* synthetic */ w08(y08 y08Var, long j, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.a.presentFragment(qx1.ra(j));
                break;
            case 1:
                y08Var.a.presentFragment(ProfileActivity.m3(j));
                break;
            default:
                k08 k08Var = y08Var.a;
                Activity parentActivity = k08Var.getParentActivity();
                int i = fqd.oj;
                bqd bqdVar = y08Var.b;
                p51 v = w51.v(parentActivity, k08Var, null, 1, this.c, 1, fqd.u0(i, bqdVar), fqd.u0(fqd.qj, bqdVar), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
        }
    }
}
