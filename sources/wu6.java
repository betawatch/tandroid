// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class wu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ wu6(hw6 hw6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = hw6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        hw6 hw6Var = this.b;
        switch (b) {
            case 0:
                hw6Var.getNotificationCenter().k(57, Long.valueOf(t87.B0(((t87) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    am6 am6Var = new am6();
                    am6 am6Var2 = new am6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            pj7.c((TLRPC.Message) arrayList.get(i), am6Var, am6Var2);
                        } catch (Exception e) {
                            hw6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    hw6Var.getMessagesStorage().K0(am6Var, am6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
