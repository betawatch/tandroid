// default package

import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by2 b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ vx2(by2 by2Var, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = by2Var;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                by2 by2Var = this.b;
                Utilities.e.b(new vx2(by2Var, this.c, this.d, (byte) 1));
                if (!by2Var.e) {
                    by2Var.e = true;
                    zl7 messagesStorage = by2Var.getMessagesStorage();
                    messagesStorage.a.b(new zk7(messagesStorage, false, (byte) 0));
                    break;
                }
                break;
            default:
                by2 by2Var2 = this.b;
                HashMap hashMap = this.c;
                HashMap hashMap2 = this.d;
                by2Var2.l0 = hashMap;
                by2Var2.m0 = hashMap2;
                break;
        }
    }
}
