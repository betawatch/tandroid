// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ HashSet d;

    public /* synthetic */ vm(ym ymVar, ArrayList arrayList, HashSet hashSet, byte b) {
        this.a = b;
        this.b = ymVar;
        this.c = arrayList;
        this.d = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashSet hashSet = this.d;
        ArrayList arrayList = this.c;
        ym ymVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new vm(ymVar, arrayList, hashSet, (byte) 1));
                break;
            default:
                ymVar.d(arrayList);
                if (!hashSet.isEmpty()) {
                    ArrayList<Long> arrayList2 = new ArrayList<>(hashSet);
                    q0e q0eVar = new q0e();
                    q0eVar.document_id = arrayList2;
                    ConnectionsManager.getInstance(ymVar.e).sendRequest(q0eVar, new wm(ymVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
