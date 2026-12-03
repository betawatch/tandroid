// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk5 b;

    public /* synthetic */ x36(nk5 nk5Var, byte b) {
        this.a = b;
        this.b = nk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nk5 nk5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    nk5Var.run();
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    nk5Var.run();
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    nk5Var.run();
                    break;
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
        }
    }
}
