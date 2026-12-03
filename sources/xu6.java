// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class xu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ xu6(iw6 iw6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = iw6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                iw6Var.getNotificationCenter().k(57, Long.valueOf(u87.B0(((u87) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                break;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    bm6 bm6Var = new bm6();
                    bm6 bm6Var2 = new bm6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            pj7.c((TLRPC.Message) arrayList.get(i), bm6Var, bm6Var2);
                        } catch (Exception e) {
                            iw6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    iw6Var.getMessagesStorage().L0(bm6Var, bm6Var2, arrayList2, arrayList3, 0);
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
