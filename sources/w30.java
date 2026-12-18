// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y30 b;
    public final /* synthetic */ String c;

    public /* synthetic */ w30(y30 y30Var, String str, byte b) {
        this.a = b;
        this.b = y30Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                y30 y30Var = this.b;
                String str = this.c;
                y30Var.f = null;
                cm.f3(new w30(y30Var, str, (byte) 1));
                break;
            default:
                y30 y30Var2 = this.b;
                String str2 = this.c;
                y30Var2.getClass();
                Utilities.g.b(new x30(y30Var2, str2, new ArrayList(y30Var2.n.p2)));
                break;
        }
    }
}
