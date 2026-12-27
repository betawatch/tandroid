// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ydh implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ydh(woh wohVar, q2g q2gVar, long j) {
        ufh ufhVar = ufh.b;
        this.c = wohVar;
        this.d = q2gVar;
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
                eeh eehVar = (eeh) obj2;
                jzf jzfVar = (jzf) obj;
                HashMap hashMap = eehVar.j;
                j3h j3hVar = j3h.f;
                if (!hashMap.containsKey(j3hVar)) {
                    vt2 vt2Var = new vt2((byte) 2);
                    whf whfVar = new whf();
                    if (!vt2Var.isEmpty()) {
                        le8.d();
                        throw null;
                    }
                    whfVar.c = vt2Var;
                    hashMap.put(j3hVar, whfVar);
                }
                whf whfVar2 = (whf) hashMap.get(j3hVar);
                Long valueOf = Long.valueOf(j);
                vt2 vt2Var2 = whfVar2.c;
                Collection collection = (Collection) vt2Var2.get(jzfVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        ns7.j("New Collection violated the Collection spec");
                        return;
                    } else {
                        whfVar2.d++;
                        vt2Var2.put(jzfVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    whfVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (eehVar.c(j3hVar, elapsedRealtime)) {
                    eehVar.i.put(j3hVar, Long.valueOf(elapsedRealtime));
                    vsf.a(1, new xmf(eehVar, (byte) 5));
                    return;
                }
                return;
            default:
                woh wohVar = (woh) obj2;
                ufh ufhVar = ufh.R1;
                q2g q2gVar = (q2g) obj;
                HashMap hashMap2 = wohVar.j;
                if (!hashMap2.containsKey(ufhVar)) {
                    vt2 vt2Var3 = new vt2((byte) 1);
                    zrh zrhVar = new zrh();
                    if (!vt2Var3.isEmpty()) {
                        le8.d();
                        throw null;
                    }
                    zrhVar.c = vt2Var3;
                    hashMap2.put(ufhVar, zrhVar);
                }
                zrh zrhVar2 = (zrh) hashMap2.get(ufhVar);
                Long valueOf2 = Long.valueOf(j);
                vt2 vt2Var4 = zrhVar2.c;
                Collection collection2 = (Collection) vt2Var4.get(q2gVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        ns7.j("New Collection violated the Collection spec");
                        return;
                    }
                    vt2Var4.put(q2gVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (wohVar.d(ufhVar, elapsedRealtime2)) {
                    wohVar.i.put(ufhVar, Long.valueOf(elapsedRealtime2));
                    vsf.a(1, new xmf(wohVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ydh(eeh eehVar, jzf jzfVar, long j) {
        this.c = eehVar;
        this.d = jzfVar;
        this.b = j;
    }
}
