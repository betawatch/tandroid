// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class yuf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yuf(v5g v5gVar, qje qjeVar, long j) {
        uwf uwfVar = uwf.b;
        this.c = v5gVar;
        this.d = qjeVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                evf evfVar = (evf) obj2;
                jge jgeVar = (jge) obj;
                HashMap hashMap = evfVar.j;
                jkf jkfVar = jkf.f;
                if (!hashMap.containsKey(jkfVar)) {
                    cu2 cu2Var = new cu2((byte) 2);
                    vyd vydVar = new vyd();
                    if (!cu2Var.isEmpty()) {
                        qe8.d();
                        throw null;
                    }
                    vydVar.c = cu2Var;
                    hashMap.put(jkfVar, vydVar);
                }
                vyd vydVar2 = (vyd) hashMap.get(jkfVar);
                Long valueOf = Long.valueOf(j);
                cu2 cu2Var2 = vydVar2.c;
                Collection collection = (Collection) cu2Var2.get(jgeVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        rs7.h("New Collection violated the Collection spec");
                        return;
                    } else {
                        vydVar2.d++;
                        cu2Var2.put(jgeVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    vydVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (evfVar.c(jkfVar, elapsedRealtime)) {
                    evfVar.i.put(jkfVar, Long.valueOf(elapsedRealtime));
                    u9e.a(1, new w3e(evfVar, (byte) 5));
                    return;
                }
                return;
            default:
                v5g v5gVar = (v5g) obj2;
                uwf uwfVar = uwf.R1;
                qje qjeVar = (qje) obj;
                HashMap hashMap2 = v5gVar.j;
                if (!hashMap2.containsKey(uwfVar)) {
                    cu2 cu2Var3 = new cu2((byte) 1);
                    y8g y8gVar = new y8g();
                    if (!cu2Var3.isEmpty()) {
                        qe8.d();
                        throw null;
                    }
                    y8gVar.c = cu2Var3;
                    hashMap2.put(uwfVar, y8gVar);
                }
                y8g y8gVar2 = (y8g) hashMap2.get(uwfVar);
                Long valueOf2 = Long.valueOf(j);
                cu2 cu2Var4 = y8gVar2.c;
                Collection collection2 = (Collection) cu2Var4.get(qjeVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        rs7.h("New Collection violated the Collection spec");
                        return;
                    }
                    cu2Var4.put(qjeVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (v5gVar.d(uwfVar, elapsedRealtime2)) {
                    v5gVar.i.put(uwfVar, Long.valueOf(elapsedRealtime2));
                    u9e.a(1, new w3e(v5gVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ yuf(evf evfVar, jge jgeVar, long j) {
        this.c = evfVar;
        this.d = jgeVar;
        this.b = j;
    }
}
