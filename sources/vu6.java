// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class vu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ vu6(gw6 gw6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gw6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        gw6 gw6Var = this.b;
        switch (b) {
            case 0:
                gw6Var.getNotificationCenter().k(57, Long.valueOf(s87.B0(((s87) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    zl6 zl6Var = new zl6();
                    zl6 zl6Var2 = new zl6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            oj7.c((TLRPC.Message) arrayList.get(i), zl6Var, zl6Var2);
                        } catch (Exception e) {
                            gw6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    gw6Var.getMessagesStorage().K0(zl6Var, zl6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }
}
