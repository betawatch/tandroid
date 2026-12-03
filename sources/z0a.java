// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1a b;

    public /* synthetic */ z0a(c1a c1aVar, byte b) {
        this.a = b;
        this.b = c1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c1a c1aVar = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = pj7.a0(c1aVar.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        a1a a1aVar = new a1a();
                        a1aVar.a = queryFinalized.stringValue(0);
                        a1aVar.b = queryFinalized.intValue(1);
                        arrayList.add(a1aVar);
                        hashMap.put(a1aVar.a, a1aVar);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new pq7((byte) 20));
                    pl.e3(new is9((Object) c1aVar, (Object) arrayList, (Object) hashMap, (byte) 8));
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                try {
                    pj7.a0(c1aVar.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
        }
    }
}
