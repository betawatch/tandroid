// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
