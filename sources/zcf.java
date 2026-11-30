// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zcf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zcf(xnf xnfVar, o1e o1eVar, long j) {
        vef vefVar = vef.b;
        this.c = xnfVar;
        this.d = o1eVar;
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
                fdf fdfVar = (fdf) obj2;
                iyd iydVar = (iyd) obj;
                HashMap hashMap = fdfVar.j;
                l2f l2fVar = l2f.f;
                if (!hashMap.containsKey(l2fVar)) {
                    vp2 vp2Var = new vp2((byte) 2);
                    rgd rgdVar = new rgd();
                    if (!vp2Var.isEmpty()) {
                        vd8.d();
                        throw null;
                    }
                    rgdVar.c = vp2Var;
                    hashMap.put(l2fVar, rgdVar);
                }
                rgd rgdVar2 = (rgd) hashMap.get(l2fVar);
                Long valueOf = Long.valueOf(j);
                vp2 vp2Var2 = rgdVar2.c;
                Collection collection = (Collection) vp2Var2.get(iydVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        j17.c("New Collection violated the Collection spec");
                        return;
                    } else {
                        rgdVar2.d++;
                        vp2Var2.put(iydVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    rgdVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (fdfVar.c(l2fVar, elapsedRealtime)) {
                    fdfVar.i.put(l2fVar, Long.valueOf(elapsedRealtime));
                    irb.c(1, new ixd(fdfVar, (byte) 3));
                    return;
                }
                return;
            default:
                xnf xnfVar = (xnf) obj2;
                vef vefVar = vef.O1;
                o1e o1eVar = (o1e) obj;
                HashMap hashMap2 = xnfVar.j;
                if (!hashMap2.containsKey(vefVar)) {
                    vp2 vp2Var3 = new vp2((byte) 1);
                    arf arfVar = new arf();
                    if (!vp2Var3.isEmpty()) {
                        vd8.d();
                        throw null;
                    }
                    arfVar.c = vp2Var3;
                    hashMap2.put(vefVar, arfVar);
                }
                arf arfVar2 = (arf) hashMap2.get(vefVar);
                Long valueOf2 = Long.valueOf(j);
                vp2 vp2Var4 = arfVar2.c;
                Collection collection2 = (Collection) vp2Var4.get(o1eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        j17.c("New Collection violated the Collection spec");
                        return;
                    }
                    vp2Var4.put(o1eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (xnfVar.d(vefVar, elapsedRealtime2)) {
                    xnfVar.i.put(vefVar, Long.valueOf(elapsedRealtime2));
                    irb.c(1, new ixd(xnfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ zcf(fdf fdfVar, iyd iydVar, long j) {
        this.c = fdfVar;
        this.d = iydVar;
        this.b = j;
    }
}
