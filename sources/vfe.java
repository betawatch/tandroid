// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vfe implements Runnable {
    public final /* synthetic */ wfe a;

    public vfe(wfe wfeVar) {
        this.a = wfeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wfe wfeVar = this.a;
        int i = wfeVar.a;
        ArrayList arrayList = wfeVar.d;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        mid midVar = new mid();
        midVar.id = new ArrayList<>();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            midVar.id.add(kq7.w1(i).n1(((Long) arrayList2.get(i2)).longValue()));
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(midVar, new oc((byte) 0), new en7(this, arrayList2, (byte) 20));
    }
}
