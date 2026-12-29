// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class z66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m66 b;

    public /* synthetic */ z66(m66 m66Var, byte b) {
        this.a = b;
        this.b = m66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m66 m66Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    m66Var.run();
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                String str2 = LaunchActivity.I1;
                try {
                    m66Var.run();
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            default:
                String str3 = LaunchActivity.I1;
                try {
                    m66Var.run();
                    break;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
        }
    }
}
