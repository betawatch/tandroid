// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class w5i implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w5i(sgi sgiVar, mug mugVar, long j) {
        r7i r7iVar = r7i.b;
        this.c = sgiVar;
        this.d = mugVar;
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
                c6i c6iVar = (c6i) obj2;
                frg frgVar = (frg) obj;
                HashMap hashMap = c6iVar.j;
                fvh fvhVar = fvh.f;
                if (!hashMap.containsKey(fvhVar)) {
                    hr2 hr2Var = new hr2((byte) 2);
                    s9g s9gVar = new s9g();
                    if (!hr2Var.isEmpty()) {
                        q78.d();
                        throw null;
                    }
                    s9gVar.c = hr2Var;
                    hashMap.put(fvhVar, s9gVar);
                }
                s9g s9gVar2 = (s9g) hashMap.get(fvhVar);
                Long valueOf = Long.valueOf(j);
                hr2 hr2Var2 = s9gVar2.c;
                Collection collection = (Collection) hr2Var2.get(frgVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        yl7.j("New Collection violated the Collection spec");
                        return;
                    } else {
                        s9gVar2.d++;
                        hr2Var2.put(frgVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    s9gVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (c6iVar.c(fvhVar, elapsedRealtime)) {
                    c6iVar.i.put(fvhVar, Long.valueOf(elapsedRealtime));
                    fhg.a(1, new u5g(c6iVar, (byte) 9));
                    return;
                }
                return;
            default:
                sgi sgiVar = (sgi) obj2;
                r7i r7iVar = r7i.R1;
                mug mugVar = (mug) obj;
                HashMap hashMap2 = sgiVar.j;
                if (!hashMap2.containsKey(r7iVar)) {
                    hr2 hr2Var3 = new hr2((byte) 1);
                    vji vjiVar = new vji();
                    if (!hr2Var3.isEmpty()) {
                        q78.d();
                        throw null;
                    }
                    vjiVar.c = hr2Var3;
                    hashMap2.put(r7iVar, vjiVar);
                }
                vji vjiVar2 = (vji) hashMap2.get(r7iVar);
                Long valueOf2 = Long.valueOf(j);
                hr2 hr2Var4 = vjiVar2.c;
                Collection collection2 = (Collection) hr2Var4.get(mugVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        yl7.j("New Collection violated the Collection spec");
                        return;
                    }
                    hr2Var4.put(mugVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (sgiVar.d(r7iVar, elapsedRealtime2)) {
                    sgiVar.i.put(r7iVar, Long.valueOf(elapsedRealtime2));
                    fhg.a(1, new u5g(sgiVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ w5i(c6i c6iVar, frg frgVar, long j) {
        this.c = c6iVar;
        this.d = frgVar;
        this.b = j;
    }
}
