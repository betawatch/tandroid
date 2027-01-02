// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                    x9e x9eVar = new x9e();
                    x9eVar.document_id = arrayList2;
                    ConnectionsManager.getInstance(anVar.e).sendRequest(x9eVar, new ym(anVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
