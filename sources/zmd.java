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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zmd implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ zmd(zof zofVar) {
        this.a = (byte) 8;
        xff xffVar = xff.b;
        this.b = zofVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        hxd hxdVar;
        vtd vtdVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                gnd gndVar = (gnd) this.b;
                fi0 fi0Var = gndVar.e;
                fi0Var.k(0);
                ri0 ri0Var = aud.i;
                fi0Var.j(24, gndVar.d, ri0Var);
                gndVar.c(ri0Var);
                return;
            case 1:
                bzd bzdVar = (bzd) this.b;
                if (bzdVar == null || (hxdVar = bzdVar.n) == null) {
                    return;
                }
                this.b = null;
                if (hxdVar.isDone()) {
                    Object obj = bzdVar.a;
                    if (obj == null) {
                        if (hxdVar.isDone()) {
                            if (kud.h.f(bzdVar, null, bzd.h(hxdVar))) {
                                bzd.j(bzdVar);
                                return;
                            }
                            return;
                        }
                        ttd ttdVar = new ttd(bzdVar, hxdVar);
                        if (kud.h.f(bzdVar, null, ttdVar)) {
                            try {
                                hxdVar.c(ttdVar, kvd.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    vtdVar = new vtd(th);
                                } catch (Error | Exception unused) {
                                    vtdVar = vtd.b;
                                }
                                kud.h.f(bzdVar, ttdVar, vtdVar);
                                return;
                            }
                        }
                        obj = bzdVar.a;
                    }
                    if (obj instanceof std) {
                        hxdVar.cancel(((std) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = bzdVar.r;
                    bzdVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (kud.h.f(bzdVar, null, new vtd(new pyd(str)))) {
                                bzd.j(bzdVar);
                            }
                            throw th2;
                        }
                    }
                    if (kud.h.f(bzdVar, null, new vtd(new pyd(str + ": " + hxdVar.toString())))) {
                        bzd.j(bzdVar);
                    }
                    hxdVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    hxdVar.cancel(true);
                    throw th3;
                }
            case 2:
                List list = ((xyd) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                n2f n2fVar = (n2f) this.b;
                v6f v6fVar = n2fVar.g;
                if (v6fVar != null) {
                    n2fVar.a.a((gef) n2fVar.c.b(v6fVar).a(), nr7.z3);
                }
                n2fVar.e();
                return;
            case 4:
                qff qffVar = (qff) this.b;
                HashSet hashSet = qffVar.f;
                SharedPreferences sharedPreferences = qffVar.b;
                HashSet hashSet2 = qffVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = qffVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    qff.i.b("Upload the feature usage report.", new Object[0]);
                    odf l = rdf.l();
                    String str2 = qff.j;
                    l.c();
                    rdf.n((rdf) l.b, str2);
                    String str3 = qffVar.c;
                    l.c();
                    rdf.m((rdf) l.b, str3);
                    rdf rdfVar = (rdf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    vcf l2 = ycf.l();
                    l2.c();
                    ycf.n((ycf) l2.b, arrayList);
                    l2.c();
                    ycf.m((ycf) l2.b, rdfVar);
                    ycf ycfVar = (ycf) l2.a();
                    eef m = gef.m();
                    m.c();
                    gef.s((gef) m.b, ycfVar);
                    qffVar.a.a((gef) m.a(), nr7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((sbf) it.next()).a);
                            String i2 = m00.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = m00.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = m00.i("feature_usage_timestamp_reported_feature_", num);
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
                    qffVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 5:
                hef hefVar = (hef) this.b;
                n3f n3fVar = n3f.f;
                HashMap hashMap = hefVar.j;
                uhd uhdVar = (uhd) hashMap.get(n3fVar);
                if (uhdVar != null) {
                    uhd uhdVar2 = uhdVar;
                    ofd ofdVar = uhdVar2.a;
                    if (ofdVar == null) {
                        uhd uhdVar3 = uhdVar2;
                        ofd ofdVar2 = new ofd(uhdVar3, uhdVar3.c);
                        uhdVar2.a = ofdVar2;
                        ofdVar = ofdVar2;
                    }
                    Iterator it2 = ofdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) uhdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new vfd(uhdVar, next, list2, null) : new m3(uhdVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        qze qzeVar = new qze();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        qzeVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        qzeVar.a = Long.valueOf(hef.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        qzeVar.f = Long.valueOf(hef.a(arrayList2, d) & Long.MAX_VALUE);
                        qzeVar.e = Long.valueOf(hef.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        qzeVar.d = Long.valueOf(hef.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        qzeVar.b = Long.valueOf(hef.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        c0f c0fVar = new c0f(qzeVar);
                        int size2 = arrayList2.size();
                        dp dpVar = new dp();
                        dpVar.c = c3f.b;
                        mxd mxdVar = new mxd((byte) 1);
                        mxdVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        mxdVar.b = (kzd) next;
                        mxdVar.d = c0fVar;
                        dpVar.f = new wzd(mxdVar);
                        nsb.c(1, new rd1(hefVar, new px(dpVar, 0), n3fVar, hefVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(n3fVar);
                    return;
                }
                return;
            case 6:
                ((rqf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                zof zofVar = (zof) this.b;
                xff xffVar = xff.O1;
                HashMap hashMap2 = zofVar.j;
                csf csfVar = (csf) hashMap2.get(xffVar);
                if (csfVar != null) {
                    csf csfVar2 = csfVar;
                    faf fafVar = csfVar2.a;
                    if (fafVar == null) {
                        csf csfVar3 = csfVar2;
                        faf fafVar2 = new faf(csfVar3, csfVar3.c);
                        csfVar2.a = fafVar2;
                        fafVar = fafVar2;
                    }
                    Iterator it3 = fafVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) csfVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new hlf(csfVar, next2, list3, m3Var) : new m3(csfVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        qze qzeVar2 = new qze();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        qzeVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        qzeVar2.a = Long.valueOf(zof.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        qzeVar2.f = Long.valueOf(zof.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        qzeVar2.e = Long.valueOf(zof.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        qzeVar2.d = Long.valueOf(zof.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        qzeVar2.b = Long.valueOf(zof.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        ldf ldfVar = new ldf(qzeVar2);
                        int size4 = arrayList3.size();
                        ef4 ef4Var = new ef4();
                        ef4Var.c = dff.b;
                        mxd mxdVar2 = new mxd((byte) 3);
                        mxdVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        mxdVar2.b = (q2e) next2;
                        mxdVar2.d = ldfVar;
                        ef4Var.h = new a3e(mxdVar2);
                        zof zofVar2 = zofVar;
                        xff xffVar2 = xffVar;
                        nsb.c(1, new rd1(zofVar2, new px(ef4Var, 0), xffVar2, zofVar.c(), (byte) 5));
                        xffVar = xffVar2;
                        zofVar = zofVar2;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(xffVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ zmd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zmd(pfd pfdVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public /* synthetic */ zmd() {
        this.a = (byte) 1;
    }
}
