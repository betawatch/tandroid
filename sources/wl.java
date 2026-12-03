// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ wl(zl zlVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = zlVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        zl zlVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new wl(zlVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                zlVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    TLRPC.TL_messages_getCustomEmojiDocuments tL_messages_getCustomEmojiDocuments = new TLRPC.TL_messages_getCustomEmojiDocuments();
                    tL_messages_getCustomEmojiDocuments.document_id = arrayList2;
                    ConnectionsManager.getInstance(zlVar.e).sendRequest(tL_messages_getCustomEmojiDocuments, new xl(zlVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
