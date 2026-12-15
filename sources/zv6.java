// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class zv6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ my6 b;
    public final /* synthetic */ vl7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ zv6(my6 my6Var, vl7 vl7Var, TLRPC.Message message) {
        this.b = my6Var;
        this.c = vl7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        vl7 vl7Var = this.c;
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                my6Var.getNotificationCenter().k(72, message, vl7Var);
                break;
            default:
                ro6 ro6Var = my6Var.B1;
                HashMap hashMap = my6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(vl7Var);
                hashMap.put(vl7Var, message);
                ro6 ro6Var2 = my6Var.z1;
                ArrayList arrayList = (ArrayList) ro6Var2.f(vl7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                ro6Var2.k(vl7Var.a, arrayList);
                if (xa7.v0(message) == 0) {
                    if (message2 != null) {
                        ro6Var.e(message2.id);
                    }
                    ro6Var.k(message.id, vl7Var);
                }
                my6Var.getNotificationCenter().k(72, message, vl7Var);
                break;
        }
    }

    public /* synthetic */ zv6(my6 my6Var, TLRPC.Message message, vl7 vl7Var) {
        this.b = my6Var;
        this.d = message;
        this.c = vl7Var;
    }
}
