// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk5 b;

    public /* synthetic */ z36(pk5 pk5Var, byte b) {
        this.a = b;
        this.b = pk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk5 pk5Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    pk5Var.run();
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.C1;
                try {
                    pk5Var.run();
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.C1;
                try {
                    pk5Var.run();
                    break;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
        }
    }
}
