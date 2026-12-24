// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class wmf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wmf(uxf uxfVar, lbe lbeVar, long j) {
        rof rofVar = rof.b;
        this.c = uxfVar;
        this.d = lbeVar;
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
                cnf cnfVar = (cnf) obj2;
                f8e f8eVar = (f8e) obj;
                HashMap hashMap = cnfVar.j;
                gcf gcfVar = gcf.f;
                if (!hashMap.containsKey(gcfVar)) {
                    ur2 ur2Var = new ur2((byte) 2);
                    oqd oqdVar = new oqd();
                    if (!ur2Var.isEmpty()) {
                        ze8.h();
                        throw null;
                    }
                    oqdVar.c = ur2Var;
                    hashMap.put(gcfVar, oqdVar);
                }
                oqd oqdVar2 = (oqd) hashMap.get(gcfVar);
                Long valueOf = Long.valueOf(j);
                ur2 ur2Var2 = oqdVar2.c;
                Collection collection = (Collection) ur2Var2.get(f8eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        o67.b("New Collection violated the Collection spec");
                        return;
                    } else {
                        oqdVar2.d++;
                        ur2Var2.put(f8eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    oqdVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (cnfVar.c(gcfVar, elapsedRealtime)) {
                    cnfVar.i.put(gcfVar, Long.valueOf(elapsedRealtime));
                    m0c.c(1, new uvd(cnfVar, (byte) 5));
                    return;
                }
                return;
            default:
                uxf uxfVar = (uxf) obj2;
                rof rofVar = rof.O1;
                lbe lbeVar = (lbe) obj;
                HashMap hashMap2 = uxfVar.j;
                if (!hashMap2.containsKey(rofVar)) {
                    ur2 ur2Var3 = new ur2((byte) 1);
                    x0g x0gVar = new x0g();
                    if (!ur2Var3.isEmpty()) {
                        ze8.h();
                        throw null;
                    }
                    x0gVar.c = ur2Var3;
                    hashMap2.put(rofVar, x0gVar);
                }
                x0g x0gVar2 = (x0g) hashMap2.get(rofVar);
                Long valueOf2 = Long.valueOf(j);
                ur2 ur2Var4 = x0gVar2.c;
                Collection collection2 = (Collection) ur2Var4.get(lbeVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        o67.b("New Collection violated the Collection spec");
                        return;
                    }
                    ur2Var4.put(lbeVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (uxfVar.d(rofVar, elapsedRealtime2)) {
                    uxfVar.i.put(rofVar, Long.valueOf(elapsedRealtime2));
                    m0c.c(1, new uvd(uxfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ wmf(cnf cnfVar, f8e f8eVar, long j) {
        this.c = cnfVar;
        this.d = f8eVar;
        this.b = j;
    }
}
