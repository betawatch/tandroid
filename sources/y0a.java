// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1a b;

    public /* synthetic */ y0a(b1a b1aVar, byte b) {
        this.a = b;
        this.b = b1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b1a b1aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = oj7.a0(b1aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        z0a z0aVar = new z0a();
                        z0aVar.a = queryFinalized.stringValue(0);
                        z0aVar.b = queryFinalized.intValue(1);
                        arrayList.add(z0aVar);
                        hashMap.put(z0aVar.a, z0aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new oq7((byte) 20));
                    ol.d3(new hs9((Object) b1aVar, (Object) arrayList, (Object) hashMap, (byte) 8));
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                try {
                    oj7.a0(b1aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
        }
    }
}
