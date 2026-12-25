// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_reorderStarGiftCollections;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dya b;

    public /* synthetic */ v99(dya dyaVar, byte b) {
        this.a = b;
        this.b = dyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dya dyaVar = this.b;
        switch (b) {
            case 0:
                pfb pfbVar = dyaVar.e;
                pfbVar.getClass();
                TLMethod_payments_reorderStarGiftCollections tLMethod_payments_reorderStarGiftCollections = new TLMethod_payments_reorderStarGiftCollections();
                int i = pfbVar.a;
                tLMethod_payments_reorderStarGiftCollections.peer = cq7.w1(i).n1(pfbVar.b);
                ArrayList arrayList = pfbVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    tLMethod_payments_reorderStarGiftCollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_reorderStarGiftCollections, null);
                pfbVar.j();
                break;
            case 1:
                dyaVar.setReorderingCollections(true);
                break;
            case 2:
                dyaVar.a();
                break;
            default:
                dyaVar.s();
                break;
        }
    }
}
