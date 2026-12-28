// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                    vxd vxdVar = new vxd();
                    vxdVar.document_id = arrayList2;
                    ConnectionsManager.getInstance(ymVar.e).sendRequest(vxdVar, new wm(ymVar, arrayList2, (byte) 0));
                    break;
                }
                break;
        }
    }
}
