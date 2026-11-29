// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi5 b;

    public /* synthetic */ y16(hi5 hi5Var, byte b) {
        this.a = b;
        this.b = hi5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hi5 hi5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    hi5Var.run();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    hi5Var.run();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    hi5Var.run();
                    break;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
        }
    }
}
