// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok5 b;

    public /* synthetic */ y36(ok5 ok5Var, byte b) {
        this.a = b;
        this.b = ok5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ok5 ok5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    ok5Var.run();
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    ok5Var.run();
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    ok5Var.run();
                    break;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
        }
    }
}
