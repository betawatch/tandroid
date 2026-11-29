// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class xs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ xs6(iu6 iu6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                iu6Var.getNotificationCenter().k(57, Long.valueOf(s67.B0(((s67) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    zj6 zj6Var = new zj6();
                    zj6 zj6Var2 = new zj6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            nh7.c((TLRPC.Message) arrayList.get(i), zj6Var, zj6Var2);
                        } catch (Exception e) {
                            iu6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    iu6Var.getMessagesStorage().K0(zj6Var, zj6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }
}
