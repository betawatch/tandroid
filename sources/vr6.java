// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vr6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ iu6 b;
    public final /* synthetic */ mh7 c;
    public final /* synthetic */ TLRPC.Message d;

    public /* synthetic */ vr6(iu6 iu6Var, mh7 mh7Var, TLRPC.Message message) {
        this.b = iu6Var;
        this.c = mh7Var;
        this.d = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.d;
        mh7 mh7Var = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                iu6Var.getNotificationCenter().k(70, message, mh7Var);
                break;
            default:
                zj6 zj6Var = iu6Var.B1;
                HashMap hashMap = iu6Var.A1;
                TLRPC.Message message2 = (TLRPC.Message) hashMap.get(mh7Var);
                hashMap.put(mh7Var, message);
                zj6 zj6Var2 = iu6Var.z1;
                ArrayList arrayList = (ArrayList) zj6Var2.f(mh7Var.a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(message);
                zj6Var2.k(mh7Var.a, arrayList);
                if (s67.v0(message) == 0) {
                    if (message2 != null) {
                        zj6Var.e(message2.id);
                    }
                    zj6Var.k(message.id, mh7Var);
                }
                iu6Var.getNotificationCenter().k(70, message, mh7Var);
                break;
        }
    }

    public /* synthetic */ vr6(iu6 iu6Var, TLRPC.Message message, mh7 mh7Var) {
        this.b = iu6Var;
        this.d = message;
        this.c = mh7Var;
    }
}
