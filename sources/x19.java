// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ loa b;

    public /* synthetic */ x19(loa loaVar, byte b) {
        this.a = b;
        this.b = loaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        loa loaVar = this.b;
        switch (b) {
            case 0:
                e5b e5bVar = loaVar.e;
                e5bVar.getClass();
                t6e t6eVar = new t6e();
                t6eVar.order = new ArrayList<>();
                int i = e5bVar.a;
                t6eVar.peer = gj7.w1(i).n1(e5bVar.b);
                ArrayList arrayList = e5bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    t6eVar.order.add(Integer.valueOf(((iqc) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(t6eVar, null);
                e5bVar.j();
                break;
            case 1:
                loaVar.setReorderingCollections(true);
                break;
            case 2:
                loaVar.a();
                break;
            default:
                loaVar.s();
                break;
        }
    }
}
