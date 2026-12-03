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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class znd implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ znd(zpf zpfVar) {
        this.a = (byte) 8;
        xgf xgfVar = xgf.b;
        this.b = zpfVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        hyd hydVar;
        uud uudVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                god godVar = (god) this.b;
                ti0 ti0Var = godVar.e;
                ti0Var.k(0);
                fj0 fj0Var = zud.i;
                ti0Var.j(24, godVar.d, fj0Var);
                godVar.c(fj0Var);
                return;
            case 1:
                b0e b0eVar = (b0e) this.b;
                if (b0eVar == null || (hydVar = b0eVar.n) == null) {
                    return;
                }
                this.b = null;
                if (hydVar.isDone()) {
                    Object obj = b0eVar.a;
                    if (obj == null) {
                        if (hydVar.isDone()) {
                            if (jvd.h.f(b0eVar, null, b0e.h(hydVar))) {
                                b0e.j(b0eVar);
                                return;
                            }
                            return;
                        }
                        sud sudVar = new sud(b0eVar, hydVar);
                        if (jvd.h.f(b0eVar, null, sudVar)) {
                            try {
                                hydVar.c(sudVar, jwd.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    uudVar = new uud(th);
                                } catch (Error | Exception unused) {
                                    uudVar = uud.b;
                                }
                                jvd.h.f(b0eVar, sudVar, uudVar);
                                return;
                            }
                        }
                        obj = b0eVar.a;
                    }
                    if (obj instanceof rud) {
                        hydVar.cancel(((rud) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = b0eVar.r;
                    b0eVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (jvd.h.f(b0eVar, null, new uud(new pzd(str)))) {
                                b0e.j(b0eVar);
                            }
                            throw th2;
                        }
                    }
                    if (jvd.h.f(b0eVar, null, new uud(new pzd(str + ": " + hydVar.toString())))) {
                        b0e.j(b0eVar);
                    }
                    hydVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    hydVar.cancel(true);
                    throw th3;
                }
            case 2:
                List list = ((xzd) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                l3f l3fVar = (l3f) this.b;
                u7f u7fVar = l3fVar.g;
                if (u7fVar != null) {
                    l3fVar.a.a((gff) l3fVar.c.b(u7fVar).a(), es7.z3);
                }
                l3fVar.e();
                return;
            case 4:
                qgf qgfVar = (qgf) this.b;
                HashSet hashSet = qgfVar.f;
                SharedPreferences sharedPreferences = qgfVar.b;
                HashSet hashSet2 = qgfVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = qgfVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    qgf.i.b("Upload the feature usage report.", new Object[0]);
                    oef l = ref.l();
                    String str2 = qgf.j;
                    l.c();
                    ref.n((ref) l.b, str2);
                    String str3 = qgfVar.c;
                    l.c();
                    ref.m((ref) l.b, str3);
                    ref refVar = (ref) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    vdf l2 = ydf.l();
                    l2.c();
                    ydf.n((ydf) l2.b, arrayList);
                    l2.c();
                    ydf.m((ydf) l2.b, refVar);
                    ydf ydfVar = (ydf) l2.a();
                    eff m = gff.m();
                    m.c();
                    gff.s((gff) m.b, ydfVar);
                    qgfVar.a.a((gff) m.a(), es7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((scf) it.next()).a);
                            String i2 = a10.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = a10.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = a10.i("feature_usage_timestamp_reported_feature_", num);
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
                    qgfVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 5:
                hff hffVar = (hff) this.b;
                l4f l4fVar = l4f.f;
                HashMap hashMap = hffVar.j;
                tid tidVar = (tid) hashMap.get(l4fVar);
                if (tidVar != null) {
                    tid tidVar2 = tidVar;
                    ngd ngdVar = tidVar2.a;
                    if (ngdVar == null) {
                        tid tidVar3 = tidVar2;
                        ngd ngdVar2 = new ngd(tidVar3, tidVar3.c);
                        tidVar2.a = ngdVar2;
                        ngdVar = ngdVar2;
                    }
                    Iterator it2 = ngdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) tidVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new ugd(tidVar, next, list2, null) : new m3(tidVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        o0f o0fVar = new o0f();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        o0fVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        o0fVar.a = Long.valueOf(hff.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        o0fVar.f = Long.valueOf(hff.a(arrayList2, d) & Long.MAX_VALUE);
                        o0fVar.e = Long.valueOf(hff.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        o0fVar.d = Long.valueOf(hff.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        o0fVar.b = Long.valueOf(hff.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        a1f a1fVar = new a1f(o0fVar);
                        int size2 = arrayList2.size();
                        rp rpVar = new rp();
                        rpVar.c = a4f.b;
                        myd mydVar = new myd((byte) 1);
                        mydVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        mydVar.b = (k0e) next;
                        mydVar.d = a1fVar;
                        rpVar.f = new w0e(mydVar);
                        zzb.c(1, new ee1(hffVar, new ey(rpVar, 0), l4fVar, hffVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(l4fVar);
                    return;
                }
                return;
            case 6:
                ((rrf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                zpf zpfVar = (zpf) this.b;
                xgf xgfVar = xgf.O1;
                HashMap hashMap2 = zpfVar.j;
                ctf ctfVar = (ctf) hashMap2.get(xgfVar);
                if (ctfVar != null) {
                    ctf ctfVar2 = ctfVar;
                    fbf fbfVar = ctfVar2.a;
                    if (fbfVar == null) {
                        ctf ctfVar3 = ctfVar2;
                        fbf fbfVar2 = new fbf(ctfVar3, ctfVar3.c);
                        ctfVar2.a = fbfVar2;
                        fbfVar = fbfVar2;
                    }
                    Iterator it3 = fbfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) ctfVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new hmf(ctfVar, next2, list3, m3Var) : new m3(ctfVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        o0f o0fVar2 = new o0f();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        o0fVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        o0fVar2.a = Long.valueOf(zpf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        o0fVar2.f = Long.valueOf(zpf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        o0fVar2.e = Long.valueOf(zpf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        o0fVar2.d = Long.valueOf(zpf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        o0fVar2.b = Long.valueOf(zpf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        lef lefVar = new lef(o0fVar2);
                        int size4 = arrayList3.size();
                        ag4 ag4Var = new ag4();
                        ag4Var.c = dgf.b;
                        myd mydVar2 = new myd((byte) 3);
                        mydVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        mydVar2.b = (q3e) next2;
                        mydVar2.d = lefVar;
                        ag4Var.h = new a4e(mydVar2);
                        zpf zpfVar2 = zpfVar;
                        xgf xgfVar2 = xgfVar;
                        zzb.c(1, new ee1(zpfVar2, new ey(ag4Var, 0), xgfVar2, zpfVar.c(), (byte) 5));
                        xgfVar = xgfVar2;
                        zpfVar = zpfVar2;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(xgfVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ znd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public znd(ogd ogdVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public /* synthetic */ znd() {
        this.a = (byte) 1;
    }
}
