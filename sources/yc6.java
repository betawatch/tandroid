// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc6 b;

    public /* synthetic */ yc6(mc6 mc6Var, byte b) {
        this.a = b;
        this.b = mc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mc6 mc6Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    mc6Var.run();
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                    break;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
        }
    }
}
