// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy9 b;

    public /* synthetic */ zx9(cy9 cy9Var, byte b) {
        this.a = b;
        this.b = cy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cy9 cy9Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteCursor queryFinalized = rg7.a0(cy9Var.m).b.queryFinalized("SELECT id, date FROM hashtag_recent_v2 WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    HashMap hashMap = new HashMap();
                    while (queryFinalized.next()) {
                        ay9 ay9Var = new ay9();
                        ay9Var.a = queryFinalized.stringValue(0);
                        ay9Var.b = queryFinalized.intValue(1);
                        arrayList.add(ay9Var);
                        hashMap.put(ay9Var.a, ay9Var);
                    }
                    queryFinalized.dispose();
                    Collections.sort(arrayList, new sn7((byte) 20));
                    gl.d3(new hp9((Object) cy9Var, (Object) arrayList, (Object) hashMap, (byte) 8));
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            default:
                try {
                    rg7.a0(cy9Var.m).b.executeFast("DELETE FROM hashtag_recent_v2 WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
        }
    }
}
