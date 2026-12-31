// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ xm(an anVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = anVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        an anVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new xm(anVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                anVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    s9e s9eVar = new s9e();
                    s9eVar.document_id = arrayList2;
                    ConnectionsManager.getInstance(anVar.e).sendRequest(s9eVar, new ym(anVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
