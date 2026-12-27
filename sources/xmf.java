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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class xmf implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ xmf(woh wohVar) {
        this.a = (byte) 8;
        ufh ufhVar = ufh.b;
        this.b = wohVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        hxf hxfVar;
        vtf vtfVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                fnf fnfVar = (fnf) this.b;
                nk0 nk0Var = fnfVar.d;
                nk0Var.k(0);
                yk0 yk0Var = auf.i;
                nk0Var.j(24, yk0Var);
                fnfVar.c(yk0Var);
                return;
            case 1:
                azf azfVar = (azf) this.b;
                if (azfVar == null || (hxfVar = azfVar.n) == null) {
                    return;
                }
                this.b = null;
                if (hxfVar.isDone()) {
                    Object obj = azfVar.a;
                    if (obj == null) {
                        if (hxfVar.isDone()) {
                            if (kuf.h.f(azfVar, null, azf.h(hxfVar))) {
                                azf.j(azfVar);
                                return;
                            }
                            return;
                        }
                        ttf ttfVar = new ttf(azfVar, hxfVar);
                        if (kuf.h.f(azfVar, null, ttfVar)) {
                            try {
                                hxfVar.c(ttfVar, kvf.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    vtfVar = new vtf(th);
                                } catch (Error | Exception unused) {
                                    vtfVar = vtf.b;
                                }
                                kuf.h.f(azfVar, ttfVar, vtfVar);
                                return;
                            }
                        }
                        obj = azfVar.a;
                    }
                    if (obj instanceof stf) {
                        hxfVar.cancel(((stf) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = azfVar.r;
                    azfVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (kuf.h.f(azfVar, null, new vtf(new oyf(str)))) {
                                azf.j(azfVar);
                            }
                            throw th2;
                        }
                    }
                    if (kuf.h.f(azfVar, null, new vtf(new oyf(str + ": " + hxfVar.toString())))) {
                        azf.j(azfVar);
                    }
                    hxfVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    hxfVar.cancel(true);
                    throw th3;
                }
            case 2:
                List list = ((wyf) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                j2h j2hVar = (j2h) this.b;
                s6h s6hVar = j2hVar.g;
                if (s6hVar != null) {
                    j2hVar.a.a((deh) j2hVar.c.b(s6hVar).a(), q28.z3);
                }
                j2hVar.e();
                return;
            case 4:
                nfh nfhVar = (nfh) this.b;
                HashSet hashSet = nfhVar.f;
                SharedPreferences sharedPreferences = nfhVar.b;
                HashSet hashSet2 = nfhVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = nfhVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    nfh.i.b("Upload the feature usage report.", new Object[0]);
                    kdh l = ndh.l();
                    String str2 = nfh.j;
                    l.c();
                    ndh.n((ndh) l.b, str2);
                    String str3 = nfhVar.c;
                    l.c();
                    ndh.m((ndh) l.b, str3);
                    ndh ndhVar = (ndh) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    sch l2 = vch.l();
                    l2.c();
                    vch.n((vch) l2.b, arrayList);
                    l2.c();
                    vch.m((vch) l2.b, ndhVar);
                    vch vchVar = (vch) l2.a();
                    beh m = deh.m();
                    m.c();
                    deh.s((deh) m.b, vchVar);
                    nfhVar.a.a((deh) m.a(), q28.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((pbh) it.next()).a);
                            String i2 = w50.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = w50.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = w50.i("feature_usage_timestamp_reported_feature_", num);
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
                    nfhVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 5:
                eeh eehVar = (eeh) this.b;
                j3h j3hVar = j3h.f;
                HashMap hashMap = eehVar.j;
                whf whfVar = (whf) hashMap.get(j3hVar);
                if (whfVar != null) {
                    whf whfVar2 = whfVar;
                    tff tffVar = whfVar2.a;
                    if (tffVar == null) {
                        whf whfVar3 = whfVar2;
                        tff tffVar2 = new tff(whfVar3, whfVar3.c);
                        whfVar2.a = tffVar2;
                        tffVar = tffVar2;
                    }
                    Iterator it2 = tffVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) whfVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new agf(whfVar, next, list2, null) : new m3(whfVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        mzg mzgVar = new mzg();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        mzgVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        mzgVar.a = Long.valueOf(eeh.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        mzgVar.f = Long.valueOf(eeh.a(arrayList2, d) & Long.MAX_VALUE);
                        mzgVar.e = Long.valueOf(eeh.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        mzgVar.d = Long.valueOf(eeh.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        mzgVar.b = Long.valueOf(eeh.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        yzg yzgVar = new yzg(mzgVar);
                        int size2 = arrayList2.size();
                        dr drVar = new dr();
                        drVar.c = y2h.b;
                        ymf ymfVar = new ymf((byte) 7);
                        ymfVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        ymfVar.b = (jzf) next;
                        ymfVar.d = yzgVar;
                        drVar.f = new vzf(ymfVar);
                        vsf.a(1, new bg1(eehVar, new rz(drVar, 0), j3hVar, eehVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(j3hVar);
                    return;
                }
                return;
            case 6:
                ((oqh) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                woh wohVar = (woh) this.b;
                ufh ufhVar = ufh.R1;
                HashMap hashMap2 = wohVar.j;
                zrh zrhVar = (zrh) hashMap2.get(ufhVar);
                if (zrhVar != null) {
                    zrh zrhVar2 = zrhVar;
                    bah bahVar = zrhVar2.a;
                    if (bahVar == null) {
                        zrh zrhVar3 = zrhVar2;
                        bah bahVar2 = new bah(zrhVar3, zrhVar3.c);
                        zrhVar2.a = bahVar2;
                        bahVar = bahVar2;
                    }
                    Iterator it3 = bahVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) zrhVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new dlh(zrhVar, next2, list3, m3Var) : new m3(zrhVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        mzg mzgVar2 = new mzg();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        mzgVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        mzgVar2.a = Long.valueOf(woh.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        mzgVar2.f = Long.valueOf(woh.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        mzgVar2.e = Long.valueOf(woh.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        mzgVar2.d = Long.valueOf(woh.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        mzgVar2.b = Long.valueOf(woh.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        idh idhVar = new idh(mzgVar2);
                        int size4 = arrayList3.size();
                        f0e f0eVar = new f0e((byte) 4);
                        f0eVar.d = afh.b;
                        ymf ymfVar2 = new ymf((byte) 9);
                        ymfVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        ymfVar2.b = (q2g) next2;
                        ymfVar2.d = idhVar;
                        f0eVar.h = new a3g(ymfVar2);
                        woh wohVar2 = wohVar;
                        ufh ufhVar2 = ufhVar;
                        vsf.a(1, new bg1(wohVar2, new rz(f0eVar, 0), ufhVar2, wohVar.c(), (byte) 5));
                        ufhVar = ufhVar2;
                        wohVar = wohVar2;
                        m3Var = null;
                        i = 3;
                    }
                    hashMap2.remove(ufhVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ xmf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xmf(uff uffVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public /* synthetic */ xmf() {
        this.a = (byte) 1;
    }
}
