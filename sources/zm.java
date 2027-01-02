// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                    hg7.c0(i).a.b(new wm(anVar, arrayList2, b2));
                    anVar.d(arrayList2);
                    byte b3 = 0;
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        if (arrayList2.get(i2) instanceof dsb) {
                            hashSet.remove(Long.valueOf(((dsb) arrayList2.get(i2)).id));
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        ArrayList<Long> arrayList3 = new ArrayList<>(hashSet);
                        x9e x9eVar = new x9e();
                        x9eVar.document_id = arrayList3;
                        ConnectionsManager.getInstance(i).sendRequest(x9eVar, new ym(anVar, arrayList3, b3));
                        break;
                    }
                }
                break;
        }
    }
}
