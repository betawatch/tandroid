// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class vz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b03 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ vz2(b03 b03Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = b03Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                b03 b03Var = this.b;
                Utilities.e.b(new vz2(b03Var, this.c, this.d, (byte) 1));
                if (!b03Var.e) {
                    b03Var.e = true;
                    at7 messagesStorage = b03Var.getMessagesStorage();
                    messagesStorage.a.b(new zr7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                b03 b03Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                b03Var2.o0 = hashMap;
                b03Var2.p0 = hashMap2;
                break;
        }
    }
}
