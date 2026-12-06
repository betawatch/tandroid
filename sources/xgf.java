// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class xgf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xgf(urf urfVar, l5e l5eVar, long j) {
        sif sifVar = sif.b;
        this.c = urfVar;
        this.d = l5eVar;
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
                dhf dhfVar = (dhf) obj2;
                f2e f2eVar = (f2e) obj;
                HashMap hashMap = dhfVar.j;
                g6f g6fVar = g6f.f;
                if (!hashMap.containsKey(g6fVar)) {
                    gr2 gr2Var = new gr2((byte) 2);
                    okd okdVar = new okd();
                    if (!gr2Var.isEmpty()) {
                        hb8.i();
                        throw null;
                    }
                    okdVar.c = gr2Var;
                    hashMap.put(g6fVar, okdVar);
                }
                okd okdVar2 = (okd) hashMap.get(g6fVar);
                Long valueOf = Long.valueOf(j);
                gr2 gr2Var2 = okdVar2.c;
                Collection collection = (Collection) gr2Var2.get(f2eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        s37.b("New Collection violated the Collection spec");
                        return;
                    } else {
                        okdVar2.d++;
                        gr2Var2.put(f2eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    okdVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (dhfVar.c(g6fVar, elapsedRealtime)) {
                    dhfVar.i.put(g6fVar, Long.valueOf(elapsedRealtime));
                    pvb.c(1, new f1e(dhfVar, (byte) 4));
                    return;
                }
                return;
            default:
                urf urfVar = (urf) obj2;
                sif sifVar = sif.O1;
                l5e l5eVar = (l5e) obj;
                HashMap hashMap2 = urfVar.j;
                if (!hashMap2.containsKey(sifVar)) {
                    gr2 gr2Var3 = new gr2((byte) 1);
                    yuf yufVar = new yuf();
                    if (!gr2Var3.isEmpty()) {
                        hb8.i();
                        throw null;
                    }
                    yufVar.c = gr2Var3;
                    hashMap2.put(sifVar, yufVar);
                }
                yuf yufVar2 = (yuf) hashMap2.get(sifVar);
                Long valueOf2 = Long.valueOf(j);
                gr2 gr2Var4 = yufVar2.c;
                Collection collection2 = (Collection) gr2Var4.get(l5eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        s37.b("New Collection violated the Collection spec");
                        return;
                    }
                    gr2Var4.put(l5eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (urfVar.d(sifVar, elapsedRealtime2)) {
                    urfVar.i.put(sifVar, Long.valueOf(elapsedRealtime2));
                    pvb.c(1, new f1e(urfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ xgf(dhf dhfVar, f2e f2eVar, long j) {
        this.c = dhfVar;
        this.d = f2eVar;
        this.b = j;
    }
}
