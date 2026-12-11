// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class we4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ we4(gf4 gf4Var, String str, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                gf4 gf4Var = this.b;
                qe4 qe4Var = (qe4) gf4Var.w.remove(this.c);
                if (qe4Var != null && ((ArrayList) qe4Var.e1.d).remove(qe4Var)) {
                    Utilities.d.b(new ge4(qe4Var, b));
                    break;
                }
                break;
            default:
                gf4 gf4Var2 = this.b;
                qe4 qe4Var2 = (qe4) gf4Var2.w.remove(this.c);
                if (qe4Var2 != null && ((ArrayList) qe4Var2.e1.d).remove(qe4Var2)) {
                    Utilities.d.b(new ge4(qe4Var2, b));
                    break;
                }
                break;
        }
    }
}
