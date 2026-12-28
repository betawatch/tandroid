// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j66 b;

    public /* synthetic */ w66(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    j66Var.run();
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    j66Var.run();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    j66Var.run();
                    break;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
        }
    }
}
