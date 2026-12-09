// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.data.DataHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class y1e implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ y1e(nsf nsfVar) {
        this.a = (byte) 7;
        ljf ljfVar = ljf.b;
        this.b = nsfVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        u0e u0eVar;
        ixd ixdVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                p2e p2eVar = (p2e) this.b;
                if (p2eVar == null || (u0eVar = p2eVar.n) == null) {
                    return;
                }
                this.b = null;
                if (u0eVar.isDone()) {
                    Object obj = p2eVar.a;
                    if (obj == null) {
                        if (u0eVar.isDone()) {
                            if (xxd.h.f(p2eVar, null, p2e.h(u0eVar))) {
                                p2e.j(p2eVar);
                                return;
                            }
                            return;
                        }
                        gxd gxdVar = new gxd(p2eVar, u0eVar);
                        if (xxd.h.f(p2eVar, null, gxdVar)) {
                            try {
                                u0eVar.c(gxdVar, xyd.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    ixdVar = new ixd(th);
                                } catch (Error | Exception unused) {
                                    ixdVar = ixd.b;
                                }
                                xxd.h.f(p2eVar, gxdVar, ixdVar);
                                return;
                            }
                        }
                        obj = p2eVar.a;
                    }
                    if (obj instanceof fxd) {
                        u0eVar.cancel(((fxd) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = p2eVar.r;
                    p2eVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (xxd.h.f(p2eVar, null, new ixd(new d2e(str)))) {
                                p2e.j(p2eVar);
                            }
                            throw th2;
                        }
                    }
                    if (xxd.h.f(p2eVar, null, new ixd(new d2e(str + ": " + u0eVar.toString())))) {
                        p2e.j(p2eVar);
                    }
                    u0eVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    u0eVar.cancel(true);
                    throw th3;
                }
            case 1:
                List list = ((l2e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 2:
                a6f a6fVar = (a6f) this.b;
                jaf jafVar = a6fVar.g;
                if (jafVar != null) {
                    a6fVar.a.a((vhf) a6fVar.c.b(jafVar).a(), dv7.z3);
                }
                a6fVar.e();
                return;
            case 3:
                ejf ejfVar = (ejf) this.b;
                HashSet hashSet = ejfVar.f;
                SharedPreferences sharedPreferences = ejfVar.b;
                HashSet hashSet2 = ejfVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = ejfVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    ejf.i.b("Upload the feature usage report.", new Object[0]);
                    chf l = fhf.l();
                    String str2 = ejf.j;
                    l.c();
                    fhf.n((fhf) l.b, str2);
                    String str3 = ejfVar.c;
                    l.c();
                    fhf.m((fhf) l.b, str3);
                    fhf fhfVar = (fhf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    jgf l2 = mgf.l();
                    l2.c();
                    mgf.n((mgf) l2.b, arrayList);
                    l2.c();
                    mgf.m((mgf) l2.b, fhfVar);
                    mgf mgfVar = (mgf) l2.a();
                    thf m = vhf.m();
                    m.c();
                    vhf.s((vhf) m.b, mgfVar);
                    ejfVar.a.a((vhf) m.a(), dv7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((gff) it.next()).a);
                            String i2 = k10.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = k10.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = k10.i("feature_usage_timestamp_reported_feature_", num);
                            if (!TextUtils.equals(i2, i3)) {
                                long j4 = j;
                                long j5 = sharedPreferences.getLong(i2, j4);
                                edit.remove(i2);
                                if (j5 != j4) {
                                    edit.putLong(i3, j5);
                                }
                                j = j4;
                            }
                        }
                    }
                    ejfVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 4:
                whf whfVar = (whf) this.b;
                a7f a7fVar = a7f.f;
                HashMap hashMap = whfVar.j;
                hld hldVar = (hld) hashMap.get(a7fVar);
                if (hldVar != null) {
                    hld hldVar2 = hldVar;
                    bjd bjdVar = hldVar2.a;
                    if (bjdVar == null) {
                        hld hldVar3 = hldVar2;
                        bjd bjdVar2 = new bjd(hldVar3, hldVar3.c);
                        hldVar2.a = bjdVar2;
                        bjdVar = bjdVar2;
                    }
                    Iterator it2 = bjdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) hldVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new ijd(hldVar, next, list2, null) : new m3(hldVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        d3f d3fVar = new d3f();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        d3fVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        d3fVar.a = Long.valueOf(whf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        d3fVar.f = Long.valueOf(whf.a(arrayList2, d) & Long.MAX_VALUE);
                        d3fVar.e = Long.valueOf(whf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        d3fVar.d = Long.valueOf(whf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        d3fVar.b = Long.valueOf(whf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        p3f p3fVar = new p3f(d3fVar);
                        int size2 = arrayList2.size();
                        dq dqVar = new dq();
                        dqVar.c = p6f.b;
                        z0e z0eVar = new z0e((byte) 1);
                        z0eVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        z0eVar.b = (y2e) next;
                        z0eVar.d = p3fVar;
                        dqVar.f = new k3e(z0eVar);
                        kwb.c(1, new oe1(whfVar, new oy(dqVar, 0), a7fVar, whfVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(a7fVar);
                    return;
                }
                return;
            case 5:
                ((fuf) this.b).g(false);
                return;
            case 6:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                nsf nsfVar = (nsf) this.b;
                ljf ljfVar = ljf.O1;
                HashMap hashMap2 = nsfVar.j;
                rvf rvfVar = (rvf) hashMap2.get(ljfVar);
                if (rvfVar != null) {
                    rvf rvfVar2 = rvfVar;
                    tdf tdfVar = rvfVar2.a;
                    if (tdfVar == null) {
                        rvf rvfVar3 = rvfVar2;
                        tdf tdfVar2 = new tdf(rvfVar3, rvfVar3.c);
                        rvfVar2.a = tdfVar2;
                        tdfVar = tdfVar2;
                    }
                    Iterator it3 = tdfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) rvfVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new vof(rvfVar, next2, list3, m3Var) : new m3(rvfVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        d3f d3fVar2 = new d3f();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        d3fVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        d3fVar2.a = Long.valueOf(nsf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        d3fVar2.f = Long.valueOf(nsf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        d3fVar2.e = Long.valueOf(nsf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        d3fVar2.d = Long.valueOf(nsf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        d3fVar2.b = Long.valueOf(nsf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        zgf zgfVar = new zgf(d3fVar2);
                        int size4 = arrayList3.size();
                        rg4 rg4Var = new rg4();
                        rg4Var.c = rif.b;
                        z0e z0eVar2 = new z0e((byte) 3);
                        z0eVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        z0eVar2.b = (e6e) next2;
                        z0eVar2.d = zgfVar;
                        rg4Var.h = new o6e(z0eVar2);
                        nsf nsfVar2 = nsfVar;
                        ljf ljfVar2 = ljfVar;
                        kwb.c(1, new oe1(nsfVar2, new oy(rg4Var, 0), ljfVar2, nsfVar.c(), (byte) 5));
                        ljfVar = ljfVar2;
                        nsfVar = nsfVar2;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(ljfVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ y1e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public y1e(cjd cjdVar, DataHolder dataHolder) {
        this.a = (byte) 6;
        this.b = dataHolder;
    }

    public /* synthetic */ y1e() {
        this.a = (byte) 0;
    }
}
