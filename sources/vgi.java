// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vgi implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vgi(qri qriVar, o5h o5hVar, long j) {
        rii riiVar = rii.b;
        this.c = qriVar;
        this.d = o5hVar;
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
                bhi bhiVar = (bhi) obj2;
                h2h h2hVar = (h2h) obj;
                HashMap hashMap = bhiVar.j;
                f6i f6iVar = f6i.f;
                if (!hashMap.containsKey(f6iVar)) {
                    wo2 wo2Var = new wo2((byte) 2);
                    vkg vkgVar = new vkg();
                    if (!wo2Var.isEmpty()) {
                        r28.d();
                        throw null;
                    }
                    vkgVar.c = wo2Var;
                    hashMap.put(f6iVar, vkgVar);
                }
                vkg vkgVar2 = (vkg) hashMap.get(f6iVar);
                Long valueOf = Long.valueOf(j);
                wo2 wo2Var2 = vkgVar2.c;
                Collection collection = (Collection) wo2Var2.get(h2hVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        ig7.j("New Collection violated the Collection spec");
                        return;
                    } else {
                        vkgVar2.d++;
                        wo2Var2.put(h2hVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    vkgVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (bhiVar.c(f6iVar, elapsedRealtime)) {
                    bhiVar.i.put(f6iVar, Long.valueOf(elapsedRealtime));
                    zlg.a(1, new g9g(bhiVar, (byte) 15));
                    return;
                }
                return;
            default:
                qri qriVar = (qri) obj2;
                rii riiVar = rii.R1;
                o5h o5hVar = (o5h) obj;
                HashMap hashMap2 = qriVar.j;
                if (!hashMap2.containsKey(riiVar)) {
                    wo2 wo2Var3 = new wo2((byte) 1);
                    tui tuiVar = new tui();
                    if (!wo2Var3.isEmpty()) {
                        r28.d();
                        throw null;
                    }
                    tuiVar.c = wo2Var3;
                    hashMap2.put(riiVar, tuiVar);
                }
                tui tuiVar2 = (tui) hashMap2.get(riiVar);
                Long valueOf2 = Long.valueOf(j);
                wo2 wo2Var4 = tuiVar2.c;
                Collection collection2 = (Collection) wo2Var4.get(o5hVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        ig7.j("New Collection violated the Collection spec");
                        return;
                    }
                    wo2Var4.put(o5hVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (qriVar.d(riiVar, elapsedRealtime2)) {
                    qriVar.i.put(riiVar, Long.valueOf(elapsedRealtime2));
                    zlg.a(1, new g9g(qriVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ vgi(bhi bhiVar, h2h h2hVar, long j) {
        this.c = bhiVar;
        this.d = h2hVar;
        this.b = j;
    }
}
