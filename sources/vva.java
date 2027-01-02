// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ vva(ny0[] ny0VarArr, long j, byte b) {
        this.a = b;
        this.b = ny0VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ny0[] ny0VarArr = this.b;
        switch (b) {
            case 0:
                ny0VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ku1.ra(j));
                    break;
                }
                break;
            case 1:
                ny0VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new fc(j));
                    break;
                }
                break;
            case 2:
                ny0VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                ny0VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 4:
                ny0VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    T5.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 5:
                ny0VarArr[0].dismiss();
                e T6 = LaunchActivity.T();
                if (T6 != null) {
                    T6.presentFragment(ku1.ra(j));
                    break;
                }
                break;
            default:
                ny0 ny0Var = ny0VarArr[0];
                if (ny0Var != null) {
                    ny0Var.dismiss();
                }
                e T7 = LaunchActivity.T();
                if (T7 != null) {
                    T7.presentFragment(ku1.ra(j));
                    break;
                }
                break;
        }
    }
}
