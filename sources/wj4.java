// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class wj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wj4(gk4 gk4Var, String str, byte b) {
        this.a = b;
        this.b = gk4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                gk4 gk4Var = this.b;
                qj4 qj4Var = (qj4) gk4Var.w.remove(this.c);
                if (qj4Var != null && ((ArrayList) qj4Var.f1.d).remove(qj4Var)) {
                    Utilities.d.b(new gj4(qj4Var, b));
                    break;
                }
                break;
            default:
                gk4 gk4Var2 = this.b;
                qj4 qj4Var2 = (qj4) gk4Var2.w.remove(this.c);
                if (qj4Var2 != null && ((ArrayList) qj4Var2.f1.d).remove(qj4Var2)) {
                    Utilities.d.b(new gj4(qj4Var2, b));
                    break;
                }
                break;
        }
    }
}
