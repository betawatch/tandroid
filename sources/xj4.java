// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class xj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xj4(hk4 hk4Var, String str, byte b) {
        this.a = b;
        this.b = hk4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                hk4 hk4Var = this.b;
                rj4 rj4Var = (rj4) hk4Var.w.remove(this.c);
                if (rj4Var != null && ((ArrayList) rj4Var.f1.d).remove(rj4Var)) {
                    Utilities.d.b(new hj4(rj4Var, b));
                    break;
                }
                break;
            default:
                hk4 hk4Var2 = this.b;
                rj4 rj4Var2 = (rj4) hk4Var2.w.remove(this.c);
                if (rj4Var2 != null && ((ArrayList) rj4Var2.f1.d).remove(rj4Var2)) {
                    Utilities.d.b(new hj4(rj4Var2, b));
                    break;
                }
                break;
        }
    }
}
