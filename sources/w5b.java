// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ w5b(vy0[] vy0VarArr, long j, byte b) {
        this.a = b;
        this.b = vy0VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        vy0[] vy0VarArr = this.b;
        switch (b) {
            case 0:
                vy0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(hw1.ha(j));
                    break;
                }
                break;
            case 1:
                vy0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new ec(j));
                    break;
                }
                break;
            case 2:
                vy0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.b3(j));
                    break;
                }
                break;
            case 3:
                vy0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.b3(j));
                    break;
                }
                break;
            case 4:
                vy0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.b3(j));
                    break;
                }
                break;
            case 5:
                vy0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(hw1.ha(j));
                    break;
                }
                break;
            default:
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(hw1.ha(j));
                    break;
                }
                break;
        }
    }
}
