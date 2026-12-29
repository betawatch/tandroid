// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ xm(ym ymVar, ArrayList arrayList, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ymVar;
        this.c = arrayList;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        ArrayList arrayList = this.c;
        ym ymVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                nm.h3(new xm(ymVar, arrayList, tLObject, b2));
                break;
            default:
                int i = ymVar.e;
                HashSet hashSet = new HashSet(arrayList);
                if (tLObject instanceof Vector) {
                    ArrayList arrayList2 = ((Vector) tLObject).objects;
                    cn7.c0(i).a.b(new um(ymVar, arrayList2, b2));
                    ymVar.d(arrayList2);
                    byte b3 = 0;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        if (arrayList2.get(i2) instanceof TLRPC.Document) {
                            hashSet.remove(Long.valueOf(((TLRPC.Document) arrayList2.get(i2)).id));
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList<Long> arrayList3 = new ArrayList<>(hashSet);
                        q0e q0eVar = new q0e();
                        q0eVar.document_id = arrayList3;
                        ConnectionsManager.getInstance(i).sendRequest(q0eVar, new wm(ymVar, arrayList3, b3));
                        break;
                    }
                }
                break;
        }
    }
}
