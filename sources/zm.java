// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ zm(an anVar, ArrayList arrayList, TLObject tLObject, byte b) {
        this.a = b;
        this.b = anVar;
        this.c = arrayList;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        ArrayList arrayList = this.c;
        an anVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                pm.h3(new zm(anVar, arrayList, tLObject, b2));
                break;
            default:
                int i = anVar.e;
                HashSet hashSet = new HashSet(arrayList);
                if (tLObject instanceof Vector) {
                    ArrayList arrayList2 = ((Vector) tLObject).objects;
                    wi7.c0(i).a.b(new wm(anVar, arrayList2, b2));
                    anVar.d(arrayList2);
                    byte b3 = 0;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        if (arrayList2.get(i2) instanceof TLRPC.Document) {
                            hashSet.remove(Long.valueOf(((TLRPC.Document) arrayList2.get(i2)).id));
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList<Long> arrayList3 = new ArrayList<>(hashSet);
                        s9e s9eVar = new s9e();
                        s9eVar.document_id = arrayList3;
                        ConnectionsManager.getInstance(i).sendRequest(s9eVar, new ym(anVar, arrayList3, b3));
                        break;
                    }
                }
                break;
        }
    }
}
