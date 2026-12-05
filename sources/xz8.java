// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ana b;

    public /* synthetic */ xz8(ana anaVar, byte b) {
        this.a = b;
        this.b = anaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ana anaVar = this.b;
        switch (b) {
            case 0:
                e4b e4bVar = anaVar.e;
                e4bVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = e4bVar.a;
                reorderstargiftcollections.peer = kh7.s1(i).j1(e4bVar.b);
                ArrayList arrayList = e4bVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                e4bVar.j();
                break;
            case 1:
                anaVar.setReorderingCollections(true);
                break;
            case 2:
                anaVar.a();
                break;
            default:
                anaVar.r();
                break;
        }
    }
}
