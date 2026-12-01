// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bla b;

    public /* synthetic */ xx8(bla blaVar, byte b) {
        this.a = b;
        this.b = blaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bla blaVar = this.b;
        switch (b) {
            case 0:
                x1b x1bVar = blaVar.e;
                x1bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = x1bVar.a;
                reorderstargiftcollections.peer = fg7.s1(i).j1(x1bVar.b);
                ArrayList arrayList = x1bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                x1bVar.j();
                break;
            case 1:
                blaVar.setReorderingCollections(true);
                break;
            case 2:
                blaVar.a();
                break;
            default:
                blaVar.p();
                break;
        }
    }
}
